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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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

    public void createCtts(Track track, uv9 uv9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ls2 ls2Var = null;
        for (int i : sampleCompositions) {
            if (ls2Var == null || ls2Var.b != i) {
                ls2Var = new ls2(1, i);
                arrayList.add(ls2Var);
            } else {
                ls2Var.a++;
            }
        }
        ms2 ms2Var = new ms2("ctts");
        ms2Var.e = Collections.EMPTY_LIST;
        bq1.r(x94.c(ms2.f, ms2Var, ms2Var, arrayList));
        ms2Var.e = arrayList;
        uv9Var.a(ms2Var);
    }

    public le4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        le4 le4Var = new le4("ftyp");
        List list = Collections.EMPTY_LIST;
        le4Var.a = "isom";
        le4Var.b = 512L;
        le4Var.c = linkedList;
        return le4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        le4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public tj7 createMovieBox(Mp4Movie mp4Movie) {
        tj7 tj7Var = new tj7("moov");
        uj7 uj7Var = new uj7("mvhd");
        uj7Var.r = 1.0d;
        uj7Var.s = 1.0f;
        nn6 nn6Var = nn6.j;
        uj7Var.w = nn6Var;
        Date date = new Date();
        bq1.r(x94.c(uj7.R, uj7Var, uj7Var, date));
        uj7Var.e = date;
        long j = 4294967296L;
        if (uke.a(date) >= 4294967296L) {
            uj7Var.h();
        }
        Date date2 = new Date();
        bq1.r(x94.c(uj7.S, uj7Var, uj7Var, date2));
        uj7Var.f = date2;
        if (uke.a(date2) >= 4294967296L) {
            uj7Var.h();
        }
        bq1.r(x94.c(uj7.V, uj7Var, uj7Var, nn6Var));
        uj7Var.w = nn6Var;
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
        bq1.r(x94.c(uj7.U, uj7Var, uj7Var, new Long(j2)));
        uj7Var.n = j2;
        if (j2 >= j4) {
            uj7Var.h();
        }
        bq1.r(x94.c(uj7.T, uj7Var, uj7Var, new Long(timescale)));
        uj7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        bq1.r(x94.c(uj7.W, uj7Var, uj7Var, new Long(size2)));
        uj7Var.x = size2;
        tj7Var.a(uj7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            tj7Var.a(createTrackBox(track3, mp4Movie));
        }
        return tj7Var;
    }

    public qz0 createStbl(Track track) {
        uv9 uv9Var = new uv9("stbl");
        createStsd(track, uv9Var);
        createStts(track, uv9Var);
        createCtts(track, uv9Var);
        createStss(track, uv9Var);
        createStsc(track, uv9Var);
        createStsz(track, uv9Var);
        createStco(track, uv9Var);
        return uv9Var;
    }

    public void createStco(Track track, uv9 uv9Var) {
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
        h3b h3bVar = new h3b("stco");
        h3bVar.f = new long[0];
        bq1.r(x94.c(h3b.n, h3bVar, h3bVar, jArr));
        h3bVar.f = jArr;
        uv9Var.a(h3bVar);
    }

    public void createStsc(Track track, uv9 uv9Var) {
        wv9 wv9Var = new wv9("stsc");
        wv9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        bq1.r(x94.c(wv9.h, wv9Var, wv9Var, linkedList));
        wv9Var.e = linkedList;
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
                    bq1.r(x94.b(wv9.f, wv9Var, wv9Var));
                    wv9Var.e.add(new vv9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        uv9Var.a(wv9Var);
    }

    public void createStsd(Track track, uv9 uv9Var) {
        uv9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, uv9 uv9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        pjb pjbVar = new pjb("stss");
        bq1.r(x94.c(pjb.h, pjbVar, pjbVar, syncSamples));
        pjbVar.e = syncSamples;
        uv9Var.a(pjbVar);
    }

    public void createStsz(Track track, uv9 uv9Var) {
        sv9 sv9Var = new sv9("stsz");
        sv9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        bq1.r(x94.c(sv9.s, sv9Var, sv9Var, jArr));
        sv9Var.f = jArr;
        uv9Var.a(sv9Var);
    }

    public void createStts(Track track, uv9 uv9Var) {
        ArrayList arrayList = new ArrayList();
        vub vubVar = null;
        for (long j : track.getSampleDurations()) {
            if (vubVar == null || vubVar.b != j) {
                vubVar = new vub(1L, j);
                arrayList.add(vubVar);
            } else {
                vubVar.a++;
            }
        }
        wub wubVar = new wub("stts");
        wubVar.e = Collections.EMPTY_LIST;
        bq1.r(x94.c(wub.f, wubVar, wubVar, arrayList));
        wubVar.e = arrayList;
        uv9Var.a(wubVar);
    }

    public r4c createTrackBox(Track track, Mp4Movie mp4Movie) {
        r4c r4cVar = new r4c("trak");
        w4c w4cVar = new w4c("tkhd");
        nn6 nn6Var = nn6.j;
        w4cVar.x = nn6Var;
        t1d c = x94.c(w4c.a0, w4cVar, w4cVar, new Boolean(true));
        te9.a().getClass();
        te9.b(c);
        w4cVar.g(w4cVar.d() | 1);
        t1d c2 = x94.c(w4c.b0, w4cVar, w4cVar, new Boolean(true));
        te9.a().getClass();
        te9.b(c2);
        w4cVar.g(w4cVar.d() | 2);
        t1d c3 = x94.c(w4c.c0, w4cVar, w4cVar, new Boolean(true));
        te9.a().getClass();
        te9.b(c3);
        w4cVar.g(w4cVar.d() | 4);
        if (track.isAudio()) {
            bq1.r(x94.c(w4c.X, w4cVar, w4cVar, nn6Var));
            w4cVar.x = nn6Var;
        } else {
            nn6 matrix = mp4Movie.getMatrix();
            bq1.r(x94.c(w4c.X, w4cVar, w4cVar, matrix));
            w4cVar.x = matrix;
        }
        bq1.r(x94.c(w4c.V, w4cVar, w4cVar, new Integer(0)));
        w4cVar.s = 0;
        Date creationTime = track.getCreationTime();
        bq1.r(x94.c(w4c.Q, w4cVar, w4cVar, creationTime));
        w4cVar.e = creationTime;
        if (uke.a(creationTime) >= 4294967296L) {
            w4cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        bq1.r(x94.c(w4c.T, w4cVar, w4cVar, new Long(timescale)));
        w4cVar.n = timescale;
        if (timescale >= 4294967296L) {
            w4cVar.g(1);
        }
        double height = track.getHeight();
        bq1.r(x94.c(w4c.Z, w4cVar, w4cVar, new Double(height)));
        w4cVar.E = height;
        double width = track.getWidth();
        bq1.r(x94.c(w4c.Y, w4cVar, w4cVar, new Double(width)));
        w4cVar.y = width;
        bq1.r(x94.c(w4c.U, w4cVar, w4cVar, new Integer(0)));
        w4cVar.r = 0;
        Date date = new Date();
        bq1.r(x94.c(w4c.R, w4cVar, w4cVar, date));
        w4cVar.f = date;
        if (uke.a(date) >= 4294967296L) {
            w4cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        bq1.r(x94.c(w4c.S, w4cVar, w4cVar, new Long(trackId)));
        w4cVar.h = trackId;
        float volume = track.getVolume();
        bq1.r(x94.c(w4c.W, w4cVar, w4cVar, new Float(volume)));
        w4cVar.w = volume;
        r4cVar.a(w4cVar);
        d83 d83Var = new d83("mdia", (byte) 2);
        r4cVar.a(d83Var);
        ou6 ou6Var = new ou6("mdhd");
        ou6Var.e = new Date();
        ou6Var.f = new Date();
        ou6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        bq1.r(x94.c(ou6.F, ou6Var, ou6Var, creationTime2));
        ou6Var.e = creationTime2;
        long duration = track.getDuration();
        bq1.r(x94.c(ou6.H, ou6Var, ou6Var, new Long(duration)));
        ou6Var.n = duration;
        long timeScale = track.getTimeScale();
        bq1.r(x94.c(ou6.G, ou6Var, ou6Var, new Long(timeScale)));
        ou6Var.h = timeScale;
        bq1.r(x94.c(ou6.I, ou6Var, ou6Var, "eng"));
        ou6Var.r = "eng";
        d83Var.a(ou6Var);
        cg5 cg5Var = new cg5("hdlr");
        cg5Var.f = null;
        cg5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        bq1.r(x94.c(cg5.y, cg5Var, cg5Var, str));
        cg5Var.f = str;
        String handler = track.getHandler();
        bq1.r(x94.c(cg5.E, cg5Var, cg5Var, handler));
        cg5Var.e = handler;
        d83Var.a(cg5Var);
        d83 d83Var2 = new d83("minf", (byte) 3);
        d83Var2.a(track.getMediaHeaderBox());
        d83 d83Var3 = new d83("dinf", (byte) 0);
        d83 d83Var4 = new d83("dref", (byte) 1);
        d83Var3.a(d83Var4);
        c83 c83Var = new c83("url ");
        c83Var.g(1);
        d83Var4.a(c83Var);
        d83Var2.a(d83Var3);
        d83Var2.a(createStbl(track));
        d83Var.a(d83Var2);
        return r4cVar;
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
        hm.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
    private static class InterleaveChunkMdat implements qz0 {
        private long contentSize;
        private long dataOffset;
        private ww2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // qz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(lv5.d("mdat"));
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

        @Override // qz0
        public ww2 getParent() {
            return this.parent;
        }

        @Override // qz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // qz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // qz0
        public void setParent(ww2 ww2Var) {
            this.parent = ww2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(o83 o83Var, ByteBuffer byteBuffer, long j, yz0 yz0Var) {
        }
    }

    public void createSidx(Track track, uv9 uv9Var) {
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
