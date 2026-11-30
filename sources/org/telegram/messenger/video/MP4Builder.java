package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class MP4Builder {
    private boolean splitMdat;
    private boolean wasFirstVideoFrame;
    private InterleaveChunkMdat mdat = null;
    private Mp4Movie currentMp4Movie = null;
    private FileOutputStream fos = null;
    private FileChannel fc = null;
    private long dataOffset = 0;
    private long wroteSinceLastMdat = 0;
    private boolean writeNewMdat = true;
    private HashMap<Track, long[]> track2SampleSizes = new HashMap<>();
    private ByteBuffer sizeBuffer = null;
    private boolean allowSyncFiles = true;

    private void flushCurrentMdat() {
        long position = this.fc.position();
        this.fc.position(this.mdat.getOffset());
        this.mdat.getBox(this.fc);
        this.fc.position(position);
        this.mdat.setDataOffset(0L);
        this.mdat.setContentSize(0L);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
    }

    public static long gcd(long j, long j2) {
        return j2 == 0 ? j : gcd(j2, j % j2);
    }

    public int addTrack(MediaFormat mediaFormat, boolean z) {
        return this.currentMp4Movie.addTrack(mediaFormat, z);
    }

    public void createCtts(Track track, kv9 kv9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        or2 or2Var = null;
        for (int i : sampleCompositions) {
            if (or2Var == null || or2Var.b != i) {
                or2Var = new or2(1, i);
                arrayList.add(or2Var);
            } else {
                or2Var.a++;
            }
        }
        pr2 pr2Var = new pr2("ctts");
        pr2Var.e = Collections.EMPTY_LIST;
        dp1.r(d94.c(pr2.f, pr2Var, pr2Var, arrayList));
        pr2Var.e = arrayList;
        kv9Var.a(pr2Var);
    }

    public ee4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        ee4 ee4Var = new ee4("ftyp");
        List list = Collections.EMPTY_LIST;
        ee4Var.a = "isom";
        ee4Var.b = 512L;
        ee4Var.c = linkedList;
        return ee4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        ee4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public yi7 createMovieBox(Mp4Movie mp4Movie) {
        yi7 yi7Var = new yi7("moov");
        zi7 zi7Var = new zi7("mvhd");
        zi7Var.r = 1.0d;
        zi7Var.s = 1.0f;
        tm6 tm6Var = tm6.j;
        zi7Var.w = tm6Var;
        Date date = new Date();
        dp1.r(d94.c(zi7.R, zi7Var, zi7Var, date));
        zi7Var.e = date;
        long j = 4294967296L;
        if (bke.a(date) >= 4294967296L) {
            zi7Var.h();
        }
        Date date2 = new Date();
        dp1.r(d94.c(zi7.S, zi7Var, zi7Var, date2));
        zi7Var.f = date2;
        if (bke.a(date2) >= 4294967296L) {
            zi7Var.h();
        }
        dp1.r(d94.c(zi7.V, zi7Var, zi7Var, tm6Var));
        zi7Var.w = tm6Var;
        long timescale = getTimescale(mp4Movie);
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        long j2 = 0;
        int i2 = 0;
        while (i2 < size) {
            Track track = tracks.get(i2);
            i2++;
            Track track2 = track;
            track2.prepare();
            long j3 = j;
            long duration = (track2.getDuration() * timescale) / track2.getTimeScale();
            if (duration > j2) {
                j2 = duration;
            }
            j = j3;
        }
        long j4 = j;
        dp1.r(d94.c(zi7.U, zi7Var, zi7Var, new Long(j2)));
        zi7Var.n = j2;
        if (j2 >= j4) {
            zi7Var.h();
        }
        dp1.r(d94.c(zi7.T, zi7Var, zi7Var, new Long(timescale)));
        zi7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        dp1.r(d94.c(zi7.W, zi7Var, zi7Var, new Long(size2)));
        zi7Var.x = size2;
        yi7Var.a(zi7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            yi7Var.a(createTrackBox(track3, mp4Movie));
        }
        return yi7Var;
    }

    public ry0 createStbl(Track track) {
        kv9 kv9Var = new kv9("stbl");
        createStsd(track, kv9Var);
        createStts(track, kv9Var);
        createCtts(track, kv9Var);
        createStss(track, kv9Var);
        createStsc(track, kv9Var);
        createStsz(track, kv9Var);
        createStco(track, kv9Var);
        return kv9Var;
    }

    public void createStco(Track track, kv9 kv9Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList<Sample> samples = track.getSamples();
        int size = samples.size();
        long j = -1;
        int i = 0;
        while (i < size) {
            Sample sample = samples.get(i);
            i++;
            Sample sample2 = sample;
            long offset = sample2.getOffset();
            if (j != -1 && j != offset) {
                j = -1;
            }
            if (j == -1) {
                arrayList.add(Long.valueOf(offset));
            }
            j = sample2.getSize() + offset;
        }
        long[] jArr = new long[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jArr[i2] = ((Long) arrayList.get(i2)).longValue();
        }
        b3b b3bVar = new b3b("stco");
        b3bVar.f = new long[0];
        dp1.r(d94.c(b3b.n, b3bVar, b3bVar, jArr));
        b3bVar.f = jArr;
        kv9Var.a(b3bVar);
    }

    public void createStsc(Track track, kv9 kv9Var) {
        mv9 mv9Var = new mv9("stsc");
        mv9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        dp1.r(d94.c(mv9.h, mv9Var, mv9Var, linkedList));
        mv9Var.e = linkedList;
        int size = track.getSamples().size();
        int i = -1;
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Sample sample = track.getSamples().get(i4);
            long size2 = sample.getSize() + sample.getOffset();
            i3++;
            if (i4 == size - 1 || size2 != track.getSamples().get(i4 + 1).getOffset()) {
                if (i != i3) {
                    dp1.r(d94.b(mv9.f, mv9Var, mv9Var));
                    mv9Var.e.add(new lv9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        kv9Var.a(mv9Var);
    }

    public void createStsd(Track track, kv9 kv9Var) {
        kv9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, kv9 kv9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        fjb fjbVar = new fjb("stss");
        dp1.r(d94.c(fjb.h, fjbVar, fjbVar, syncSamples));
        fjbVar.e = syncSamples;
        kv9Var.a(fjbVar);
    }

    public void createStsz(Track track, kv9 kv9Var) {
        iv9 iv9Var = new iv9("stsz");
        iv9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        dp1.r(d94.c(iv9.s, iv9Var, iv9Var, jArr));
        iv9Var.f = jArr;
        kv9Var.a(iv9Var);
    }

    public void createStts(Track track, kv9 kv9Var) {
        ArrayList arrayList = new ArrayList();
        jub jubVar = null;
        for (long j : track.getSampleDurations()) {
            if (jubVar == null || jubVar.b != j) {
                jubVar = new jub(1L, j);
                arrayList.add(jubVar);
            } else {
                jubVar.a++;
            }
        }
        kub kubVar = new kub("stts");
        kubVar.e = Collections.EMPTY_LIST;
        dp1.r(d94.c(kub.f, kubVar, kubVar, arrayList));
        kubVar.e = arrayList;
        kv9Var.a(kubVar);
    }

    public h4c createTrackBox(Track track, Mp4Movie mp4Movie) {
        h4c h4cVar = new h4c("trak");
        m4c m4cVar = new m4c("tkhd");
        tm6 tm6Var = tm6.j;
        m4cVar.x = tm6Var;
        i1d c = d94.c(m4c.a0, m4cVar, m4cVar, new Boolean(true));
        je9.a().getClass();
        je9.b(c);
        m4cVar.g(m4cVar.d() | 1);
        i1d c2 = d94.c(m4c.b0, m4cVar, m4cVar, new Boolean(true));
        je9.a().getClass();
        je9.b(c2);
        m4cVar.g(m4cVar.d() | 2);
        i1d c3 = d94.c(m4c.c0, m4cVar, m4cVar, new Boolean(true));
        je9.a().getClass();
        je9.b(c3);
        m4cVar.g(m4cVar.d() | 4);
        if (track.isAudio()) {
            dp1.r(d94.c(m4c.X, m4cVar, m4cVar, tm6Var));
            m4cVar.x = tm6Var;
        } else {
            tm6 matrix = mp4Movie.getMatrix();
            dp1.r(d94.c(m4c.X, m4cVar, m4cVar, matrix));
            m4cVar.x = matrix;
        }
        dp1.r(d94.c(m4c.V, m4cVar, m4cVar, new Integer(0)));
        m4cVar.s = 0;
        Date creationTime = track.getCreationTime();
        dp1.r(d94.c(m4c.Q, m4cVar, m4cVar, creationTime));
        m4cVar.e = creationTime;
        if (bke.a(creationTime) >= 4294967296L) {
            m4cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        dp1.r(d94.c(m4c.T, m4cVar, m4cVar, new Long(timescale)));
        m4cVar.n = timescale;
        if (timescale >= 4294967296L) {
            m4cVar.g(1);
        }
        double height = track.getHeight();
        dp1.r(d94.c(m4c.Z, m4cVar, m4cVar, new Double(height)));
        m4cVar.E = height;
        double width = track.getWidth();
        dp1.r(d94.c(m4c.Y, m4cVar, m4cVar, new Double(width)));
        m4cVar.y = width;
        dp1.r(d94.c(m4c.U, m4cVar, m4cVar, new Integer(0)));
        m4cVar.r = 0;
        Date date = new Date();
        dp1.r(d94.c(m4c.R, m4cVar, m4cVar, date));
        m4cVar.f = date;
        if (bke.a(date) >= 4294967296L) {
            m4cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        dp1.r(d94.c(m4c.S, m4cVar, m4cVar, new Long(trackId)));
        m4cVar.h = trackId;
        float volume = track.getVolume();
        dp1.r(d94.c(m4c.W, m4cVar, m4cVar, new Float(volume)));
        m4cVar.w = volume;
        h4cVar.a(m4cVar);
        e73 e73Var = new e73("mdia", (byte) 2);
        h4cVar.a(e73Var);
        ut6 ut6Var = new ut6("mdhd");
        ut6Var.e = new Date();
        ut6Var.f = new Date();
        ut6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        dp1.r(d94.c(ut6.F, ut6Var, ut6Var, creationTime2));
        ut6Var.e = creationTime2;
        long duration = track.getDuration();
        dp1.r(d94.c(ut6.H, ut6Var, ut6Var, new Long(duration)));
        ut6Var.n = duration;
        long timeScale = track.getTimeScale();
        dp1.r(d94.c(ut6.G, ut6Var, ut6Var, new Long(timeScale)));
        ut6Var.h = timeScale;
        dp1.r(d94.c(ut6.I, ut6Var, ut6Var, "eng"));
        ut6Var.r = "eng";
        e73Var.a(ut6Var);
        hf5 hf5Var = new hf5("hdlr");
        hf5Var.f = null;
        hf5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        dp1.r(d94.c(hf5.y, hf5Var, hf5Var, str));
        hf5Var.f = str;
        String handler = track.getHandler();
        dp1.r(d94.c(hf5.E, hf5Var, hf5Var, handler));
        hf5Var.e = handler;
        e73Var.a(hf5Var);
        e73 e73Var2 = new e73("minf", (byte) 3);
        e73Var2.a(track.getMediaHeaderBox());
        e73 e73Var3 = new e73("dinf", (byte) 0);
        e73 e73Var4 = new e73("dref", (byte) 1);
        e73Var3.a(e73Var4);
        d73 d73Var = new d73("url ");
        d73Var.g(1);
        e73Var4.a(d73Var);
        e73Var2.a(e73Var3);
        e73Var2.a(createStbl(track));
        e73Var.a(e73Var2);
        return h4cVar;
    }

    public void finishMovie(File file) {
        if (file == null) {
            finishMovie();
            return;
        }
        this.fos.flush();
        long position = this.fc.position();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        gl.E(this.currentMp4Movie.getCacheFile(), file);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        try {
            FileChannel channel = randomAccessFile.getChannel();
            try {
                channel.position(position);
                if (this.mdat.getContentSize() != 0) {
                    channel.position(this.mdat.getOffset());
                    this.mdat.getBox(channel);
                    channel.position(position);
                }
                this.track2SampleSizes.clear();
                ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
                int size = tracks.size();
                int i = 0;
                while (i < size) {
                    Track track = tracks.get(i);
                    i++;
                    Track track2 = track;
                    ArrayList<Sample> samples = track2.getSamples();
                    int size2 = samples.size();
                    long[] jArr = new long[size2];
                    for (int i2 = 0; i2 < size2; i2++) {
                        jArr[i2] = samples.get(i2).getSize();
                    }
                    this.track2SampleSizes.put(track2, jArr);
                }
                createMovieBox(this.currentMp4Movie).getBox(channel);
                channel.close();
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public long getLastFrameTimestamp(int i) {
        return this.currentMp4Movie.getLastFrameTimestamp(i);
    }

    public long getTimescale(Mp4Movie mp4Movie) {
        long timeScale = !mp4Movie.getTracks().isEmpty() ? mp4Movie.getTracks().iterator().next().getTimeScale() : 0L;
        ArrayList<Track> tracks = mp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            timeScale = gcd(track.getTimeScale(), timeScale);
        }
        return timeScale;
    }

    public void setAllowSyncFiles(boolean z) {
        this.allowSyncFiles = z;
    }

    public long writeSampleData(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, boolean z) {
        boolean z2;
        if (this.writeNewMdat) {
            this.mdat.setContentSize(0L);
            this.mdat.getBox(this.fc);
            this.mdat.setDataOffset(this.dataOffset);
            this.dataOffset += 16;
            this.wroteSinceLastMdat += 16;
            this.writeNewMdat = false;
        }
        InterleaveChunkMdat interleaveChunkMdat = this.mdat;
        interleaveChunkMdat.setContentSize(interleaveChunkMdat.getContentSize() + bufferInfo.size);
        long j = this.wroteSinceLastMdat + bufferInfo.size;
        this.wroteSinceLastMdat = j;
        if (j >= 32768) {
            z2 = true;
            if (this.splitMdat) {
                flushCurrentMdat();
                this.writeNewMdat = true;
            }
            this.wroteSinceLastMdat = 0L;
        } else {
            z2 = false;
        }
        this.currentMp4Movie.addSample(i, this.dataOffset, bufferInfo);
        if (z) {
            this.sizeBuffer.position(0);
            this.sizeBuffer.putInt(bufferInfo.size - 4);
            this.sizeBuffer.position(0);
            this.fc.write(this.sizeBuffer);
            byteBuffer.position(bufferInfo.offset + 4);
        } else {
            byteBuffer.position(bufferInfo.offset);
        }
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.fc.write(byteBuffer);
        this.dataOffset += bufferInfo.size;
        if (!z2) {
            return 0L;
        }
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        return this.fc.position();
    }

    /* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
    private static class InterleaveChunkMdat implements ry0 {
        private long contentSize;
        private long dataOffset;
        private zv2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // ry0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(qu5.d("mdat"));
            if (isSmallBox(size)) {
                allocate.put(new byte[8]);
            } else {
                allocate.putLong(size);
            }
            allocate.rewind();
            writableByteChannel.write(allocate);
        }

        public long getContentSize() {
            return this.contentSize;
        }

        public long getOffset() {
            return this.dataOffset;
        }

        @Override // ry0
        public zv2 getParent() {
            return this.parent;
        }

        @Override // ry0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // ry0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // ry0
        public void setParent(zv2 zv2Var) {
            this.parent = zv2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(p73 p73Var, ByteBuffer byteBuffer, long j, zy0 zy0Var) {
        }
    }

    public void createSidx(Track track, kv9 kv9Var) {
    }

    public void finishMovie() {
        if (this.mdat.getContentSize() != 0) {
            flushCurrentMdat();
        }
        ArrayList<Track> tracks = this.currentMp4Movie.getTracks();
        int size = tracks.size();
        int i = 0;
        while (i < size) {
            Track track = tracks.get(i);
            i++;
            Track track2 = track;
            ArrayList<Sample> samples = track2.getSamples();
            int size2 = samples.size();
            long[] jArr = new long[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                jArr[i2] = samples.get(i2).getSize();
            }
            this.track2SampleSizes.put(track2, jArr);
        }
        createMovieBox(this.currentMp4Movie).getBox(this.fc);
        this.fos.flush();
        if (this.allowSyncFiles) {
            this.fos.getFD().sync();
        }
        this.fc.close();
        this.fos.close();
    }
}
