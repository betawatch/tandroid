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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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

    public void createCtts(Track track, ly9 ly9Var) {
        int[] sampleCompositions = track.getSampleCompositions();
        if (sampleCompositions == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        bt2 bt2Var = null;
        for (int i : sampleCompositions) {
            if (bt2Var == null || bt2Var.b != i) {
                bt2Var = new bt2(1, i);
                arrayList.add(bt2Var);
            } else {
                bt2Var.a++;
            }
        }
        ct2 ct2Var = new ct2("ctts");
        ct2Var.e = Collections.EMPTY_LIST;
        dq1.r(va4.c(ct2.f, ct2Var, ct2Var, arrayList));
        ct2Var.e = arrayList;
        ly9Var.a(ct2Var);
    }

    public cg4 createFileTypeBox(boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add("isom");
        linkedList.add("iso2");
        linkedList.add(z ? "hvc1" : "avc1");
        linkedList.add("mp41");
        cg4 cg4Var = new cg4("ftyp");
        List list = Collections.EMPTY_LIST;
        cg4Var.a = "isom";
        cg4Var.b = 512L;
        cg4Var.c = linkedList;
        return cg4Var;
    }

    public MP4Builder createMovie(Mp4Movie mp4Movie, boolean z, boolean z2) {
        this.currentMp4Movie = mp4Movie;
        FileOutputStream fileOutputStream = new FileOutputStream(mp4Movie.getCacheFile());
        this.fos = fileOutputStream;
        this.fc = fileOutputStream.getChannel();
        cg4 createFileTypeBox = createFileTypeBox(z2);
        createFileTypeBox.getBox(this.fc);
        long size = createFileTypeBox.getSize() + this.dataOffset;
        this.dataOffset = size;
        this.wroteSinceLastMdat += size;
        this.splitMdat = z;
        this.mdat = new InterleaveChunkMdat(0);
        this.sizeBuffer = ByteBuffer.allocateDirect(4);
        return this;
    }

    public rl7 createMovieBox(Mp4Movie mp4Movie) {
        rl7 rl7Var = new rl7("moov");
        sl7 sl7Var = new sl7("mvhd");
        sl7Var.r = 1.0d;
        sl7Var.s = 1.0f;
        op6 op6Var = op6.j;
        sl7Var.w = op6Var;
        Date date = new Date();
        dq1.r(va4.c(sl7.R, sl7Var, sl7Var, date));
        sl7Var.e = date;
        long j = 4294967296L;
        if (poe.a(date) >= 4294967296L) {
            sl7Var.h();
        }
        Date date2 = new Date();
        dq1.r(va4.c(sl7.S, sl7Var, sl7Var, date2));
        sl7Var.f = date2;
        if (poe.a(date2) >= 4294967296L) {
            sl7Var.h();
        }
        dq1.r(va4.c(sl7.V, sl7Var, sl7Var, op6Var));
        sl7Var.w = op6Var;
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
        dq1.r(va4.c(sl7.U, sl7Var, sl7Var, new Long(j2)));
        sl7Var.n = j2;
        if (j2 >= j4) {
            sl7Var.h();
        }
        dq1.r(va4.c(sl7.T, sl7Var, sl7Var, new Long(timescale)));
        sl7Var.h = timescale;
        long size2 = mp4Movie.getTracks().size() + 1;
        dq1.r(va4.c(sl7.W, sl7Var, sl7Var, new Long(size2)));
        sl7Var.x = size2;
        rl7Var.a(sl7Var);
        ArrayList<Track> tracks2 = mp4Movie.getTracks();
        int size3 = tracks2.size();
        while (i < size3) {
            Track track3 = tracks2.get(i);
            i++;
            rl7Var.a(createTrackBox(track3, mp4Movie));
        }
        return rl7Var;
    }

    public pz0 createStbl(Track track) {
        ly9 ly9Var = new ly9("stbl");
        createStsd(track, ly9Var);
        createStts(track, ly9Var);
        createCtts(track, ly9Var);
        createStss(track, ly9Var);
        createStsc(track, ly9Var);
        createStsz(track, ly9Var);
        createStco(track, ly9Var);
        return ly9Var;
    }

    public void createStco(Track track, ly9 ly9Var) {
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
        f6b f6bVar = new f6b("stco");
        f6bVar.f = new long[0];
        dq1.r(va4.c(f6b.n, f6bVar, f6bVar, jArr));
        f6bVar.f = jArr;
        ly9Var.a(f6bVar);
    }

    public void createStsc(Track track, ly9 ly9Var) {
        ny9 ny9Var = new ny9("stsc");
        ny9Var.e = Collections.EMPTY_LIST;
        LinkedList linkedList = new LinkedList();
        dq1.r(va4.c(ny9.h, ny9Var, ny9Var, linkedList));
        ny9Var.e = linkedList;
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
                    dq1.r(va4.b(ny9.f, ny9Var, ny9Var));
                    ny9Var.e.add(new my9(i2, i3, 1L));
                    i = i3;
                }
                i2++;
                i3 = 0;
            }
        }
        ly9Var.a(ny9Var);
    }

    public void createStsd(Track track, ly9 ly9Var) {
        ly9Var.a(track.getSampleDescriptionBox());
    }

    public void createStss(Track track, ly9 ly9Var) {
        long[] syncSamples = track.getSyncSamples();
        if (syncSamples == null || syncSamples.length <= 0) {
            return;
        }
        lmb lmbVar = new lmb("stss");
        dq1.r(va4.c(lmb.h, lmbVar, lmbVar, syncSamples));
        lmbVar.e = syncSamples;
        ly9Var.a(lmbVar);
    }

    public void createStsz(Track track, ly9 ly9Var) {
        jy9 jy9Var = new jy9("stsz");
        jy9Var.f = new long[0];
        long[] jArr = this.track2SampleSizes.get(track);
        dq1.r(va4.c(jy9.s, jy9Var, jy9Var, jArr));
        jy9Var.f = jArr;
        ly9Var.a(jy9Var);
    }

    public void createStts(Track track, ly9 ly9Var) {
        ArrayList arrayList = new ArrayList();
        pxb pxbVar = null;
        for (long j : track.getSampleDurations()) {
            if (pxbVar == null || pxbVar.b != j) {
                pxbVar = new pxb(1L, j);
                arrayList.add(pxbVar);
            } else {
                pxbVar.a++;
            }
        }
        qxb qxbVar = new qxb("stts");
        qxbVar.e = Collections.EMPTY_LIST;
        dq1.r(va4.c(qxb.f, qxbVar, qxbVar, arrayList));
        qxbVar.e = arrayList;
        ly9Var.a(qxbVar);
    }

    public o7c createTrackBox(Track track, Mp4Movie mp4Movie) {
        o7c o7cVar = new o7c("trak");
        t7c t7cVar = new t7c("tkhd");
        op6 op6Var = op6.j;
        t7cVar.x = op6Var;
        d5d c = va4.c(t7c.a0, t7cVar, t7cVar, new Boolean(true));
        kh9.a().getClass();
        kh9.b(c);
        t7cVar.g(t7cVar.d() | 1);
        d5d c2 = va4.c(t7c.b0, t7cVar, t7cVar, new Boolean(true));
        kh9.a().getClass();
        kh9.b(c2);
        t7cVar.g(t7cVar.d() | 2);
        d5d c3 = va4.c(t7c.c0, t7cVar, t7cVar, new Boolean(true));
        kh9.a().getClass();
        kh9.b(c3);
        t7cVar.g(t7cVar.d() | 4);
        if (track.isAudio()) {
            dq1.r(va4.c(t7c.X, t7cVar, t7cVar, op6Var));
            t7cVar.x = op6Var;
        } else {
            op6 matrix = mp4Movie.getMatrix();
            dq1.r(va4.c(t7c.X, t7cVar, t7cVar, matrix));
            t7cVar.x = matrix;
        }
        dq1.r(va4.c(t7c.V, t7cVar, t7cVar, new Integer(0)));
        t7cVar.s = 0;
        Date creationTime = track.getCreationTime();
        dq1.r(va4.c(t7c.Q, t7cVar, t7cVar, creationTime));
        t7cVar.e = creationTime;
        if (poe.a(creationTime) >= 4294967296L) {
            t7cVar.h();
        }
        long timescale = (getTimescale(mp4Movie) * track.getDuration()) / track.getTimeScale();
        dq1.r(va4.c(t7c.T, t7cVar, t7cVar, new Long(timescale)));
        t7cVar.n = timescale;
        if (timescale >= 4294967296L) {
            t7cVar.g(1);
        }
        double height = track.getHeight();
        dq1.r(va4.c(t7c.Z, t7cVar, t7cVar, new Double(height)));
        t7cVar.E = height;
        double width = track.getWidth();
        dq1.r(va4.c(t7c.Y, t7cVar, t7cVar, new Double(width)));
        t7cVar.y = width;
        dq1.r(va4.c(t7c.U, t7cVar, t7cVar, new Integer(0)));
        t7cVar.r = 0;
        Date date = new Date();
        dq1.r(va4.c(t7c.R, t7cVar, t7cVar, date));
        t7cVar.f = date;
        if (poe.a(date) >= 4294967296L) {
            t7cVar.h();
        }
        long trackId = track.getTrackId() + 1;
        dq1.r(va4.c(t7c.S, t7cVar, t7cVar, new Long(trackId)));
        t7cVar.h = trackId;
        float volume = track.getVolume();
        dq1.r(va4.c(t7c.W, t7cVar, t7cVar, new Float(volume)));
        t7cVar.w = volume;
        o7cVar.a(t7cVar);
        v83 v83Var = new v83("mdia", (byte) 2);
        o7cVar.a(v83Var);
        ow6 ow6Var = new ow6("mdhd");
        ow6Var.e = new Date();
        ow6Var.f = new Date();
        ow6Var.r = "eng";
        Date creationTime2 = track.getCreationTime();
        dq1.r(va4.c(ow6.F, ow6Var, ow6Var, creationTime2));
        ow6Var.e = creationTime2;
        long duration = track.getDuration();
        dq1.r(va4.c(ow6.H, ow6Var, ow6Var, new Long(duration)));
        ow6Var.n = duration;
        long timeScale = track.getTimeScale();
        dq1.r(va4.c(ow6.G, ow6Var, ow6Var, new Long(timeScale)));
        ow6Var.h = timeScale;
        dq1.r(va4.c(ow6.I, ow6Var, ow6Var, "eng"));
        ow6Var.r = "eng";
        v83Var.a(ow6Var);
        ei5 ei5Var = new ei5("hdlr");
        ei5Var.f = null;
        ei5Var.s = true;
        String str = track.isAudio() ? "SoundHandle" : "VideoHandle";
        dq1.r(va4.c(ei5.y, ei5Var, ei5Var, str));
        ei5Var.f = str;
        String handler = track.getHandler();
        dq1.r(va4.c(ei5.E, ei5Var, ei5Var, handler));
        ei5Var.e = handler;
        v83Var.a(ei5Var);
        v83 v83Var2 = new v83("minf", (byte) 3);
        v83Var2.a(track.getMediaHeaderBox());
        v83 v83Var3 = new v83("dinf", (byte) 0);
        v83 v83Var4 = new v83("dref", (byte) 1);
        v83Var3.a(v83Var4);
        u83 u83Var = new u83("url ");
        u83Var.g(1);
        v83Var4.a(u83Var);
        v83Var2.a(v83Var3);
        v83Var2.a(createStbl(track));
        v83Var.a(v83Var2);
        return o7cVar;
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
        pl.E(this.currentMp4Movie.getCacheFile(), file);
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

    /* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
    private static class InterleaveChunkMdat implements pz0 {
        private long contentSize;
        private long dataOffset;
        private ox2 parent;

        private InterleaveChunkMdat() {
            this.contentSize = 1073741824L;
            this.dataOffset = 0L;
        }

        private boolean isSmallBox(long j) {
            return j + 8 < 4294967296L;
        }

        @Override // pz0
        public void getBox(WritableByteChannel writableByteChannel) {
            ByteBuffer allocate = ByteBuffer.allocate(16);
            long size = getSize();
            if (isSmallBox(size)) {
                allocate.putInt((int) size);
            } else {
                allocate.putInt(1);
            }
            allocate.put(nx5.d("mdat"));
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

        @Override // pz0
        public ox2 getParent() {
            return this.parent;
        }

        @Override // pz0
        public long getSize() {
            return this.contentSize + 16;
        }

        @Override // pz0
        public String getType() {
            return "mdat";
        }

        public void setContentSize(long j) {
            this.contentSize = j;
        }

        public void setDataOffset(long j) {
            this.dataOffset = j;
        }

        @Override // pz0
        public void setParent(ox2 ox2Var) {
            this.parent = ox2Var;
        }

        public /* synthetic */ InterleaveChunkMdat(int i) {
            this();
        }

        public void parse(g93 g93Var, ByteBuffer byteBuffer, long j, xz0 xz0Var) {
        }
    }

    public void createSidx(Track track, ly9 ly9Var) {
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
