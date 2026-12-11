package org.telegram.messenger.video;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private o3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private j0a sampleDescriptionBox;
    private long[] sampleDurations;
    private LinkedList<Integer> syncSamples;
    private int timeScale;
    private long trackId;
    private float volume;
    private int width;
    private ArrayList<Sample> samples = new ArrayList<>();
    private long duration = 0;
    private Date creationTime = new Date();
    private ArrayList<SamplePresentationTime> samplePresentationTimes = new ArrayList<>();
    private boolean first = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
    static class SamplePresentationTime {
        private long dt;
        private int index;
        private long presentationTime;

        public SamplePresentationTime(int i, long j) {
            this.index = i;
            this.presentationTime = j;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        samplingFrequencyIndexMap = hashMap;
        hashMap.put(96000, 0);
        samplingFrequencyIndexMap.put(88200, 1);
        samplingFrequencyIndexMap.put(64000, 2);
        samplingFrequencyIndexMap.put(48000, 3);
        samplingFrequencyIndexMap.put(44100, 4);
        samplingFrequencyIndexMap.put(32000, 5);
        samplingFrequencyIndexMap.put(24000, 6);
        samplingFrequencyIndexMap.put(22050, 7);
        samplingFrequencyIndexMap.put(Integer.valueOf(zd1.AUDIO_CONTENT_SAMPLING_RATE), 8);
        samplingFrequencyIndexMap.put(12000, 9);
        samplingFrequencyIndexMap.put(11025, 10);
        samplingFrequencyIndexMap.put(8000, 11);
    }

    public Track(int i, MediaFormat mediaFormat, boolean z) {
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        this.syncSamples = null;
        this.volume = 0.0f;
        this.trackId = i;
        this.isAudio = z;
        if (z) {
            this.volume = 1.0f;
            this.timeScale = mediaFormat.getInteger("sample-rate");
            this.handler = "soun";
            this.headerBox = new lwa("smhd");
            this.sampleDescriptionBox = new j0a();
            y40 y40Var = new y40("mp4a");
            y40Var.f = mediaFormat.getInteger("channel-count");
            y40Var.n = mediaFormat.getInteger("sample-rate");
            y40Var.h = (byte) 16;
            lv3 lv3Var = new lv3("esds");
            kv3 kv3Var = new kv3();
            kv3Var.i = 0;
            kv3Var.o = new ArrayList();
            kv3Var.d = 0;
            nz9 nz9Var = new nz9();
            nz9Var.d = 2;
            kv3Var.n = nz9Var;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            vb3 vb3Var = new vb3();
            vb3Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                vb3Var.d = ru7.p1;
            } else {
                vb3Var.d = 64;
            }
            vb3Var.e = 5;
            vb3Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                vb3Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                vb3Var.h = 96000L;
            }
            vb3Var.i = this.timeScale;
            g50 g50Var = new g50();
            g50Var.e = 2;
            g50Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) y40Var.n)).intValue();
            g50Var.h = y40Var.f;
            vb3Var.j = g50Var;
            kv3Var.m = vb3Var;
            ByteBuffer allocate = ByteBuffer.allocate(kv3Var.c());
            dze.f(3, allocate);
            allocate.put((byte) ((kv3Var.c() - 2) & ru7.d4));
            dze.d(kv3Var.d, allocate);
            allocate.put((byte) (((kv3Var.e << 7) | (kv3Var.f << 6) | (kv3Var.g << 5) | (kv3Var.h & 31)) & ru7.d4));
            if (kv3Var.e > 0) {
                dze.d(kv3Var.k, allocate);
            }
            if (kv3Var.f > 0) {
                allocate.put((byte) (kv3Var.i & ru7.d4));
                allocate.put(pbf.a(kv3Var.j));
                i2 = 0;
                allocate.put((byte) 0);
            } else {
                i2 = 0;
            }
            if (kv3Var.g > 0) {
                dze.d(kv3Var.l, allocate);
            }
            vb3 vb3Var2 = kv3Var.m;
            g50 g50Var2 = vb3Var2.j;
            if (g50Var2 == null) {
                i3 = i2;
            } else {
                if (g50Var2.e != 2) {
                    odc.f("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            dze.f(4, allocate2);
            g50 g50Var3 = vb3Var2.j;
            if (g50Var3 == null) {
                i4 = i2;
            } else {
                if (g50Var3.e != 2) {
                    odc.f("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & ru7.d4));
            allocate2.put((byte) (vb3Var2.d & ru7.d4));
            allocate2.put((byte) (((vb3Var2.e << 2) | (vb3Var2.f << 1) | 1) & ru7.d4));
            dze.e(vb3Var2.g, allocate2);
            allocate2.putInt((int) vb3Var2.h);
            allocate2.putInt((int) vb3Var2.i);
            g50 g50Var4 = vb3Var2.j;
            if (g50Var4 != null) {
                if (g50Var4.e != 2) {
                    odc.f("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                dze.f(5, allocate3);
                if (g50Var4.e != 2) {
                    odc.f("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                oy7 oy7Var = new oy7(allocate3, (byte) 2);
                oy7Var.c(g50Var4.e, 5);
                oy7Var.c(g50Var4.f, 4);
                if (g50Var4.f == 15) {
                    odc.f("can't serialize that yet");
                    throw null;
                }
                oy7Var.c(g50Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            nz9 nz9Var2 = kv3Var.n;
            nz9Var2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            dze.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (nz9Var2.d & ru7.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            kq1.s(bb4.c(f2.h, lv3Var, lv3Var, allocate));
            lv3Var.e = allocate;
            y40Var.a(lv3Var);
            this.sampleDescriptionBox.a(y40Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        mnc mncVar = new mnc("vmhd");
        mncVar.e = 0;
        mncVar.f = new int[3];
        mncVar.g(1);
        this.headerBox = mncVar;
        this.sampleDescriptionBox = new j0a();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                prc prcVar = new prc("mp4v");
                prcVar.f = this.width;
                prcVar.h = this.height;
                this.sampleDescriptionBox.a(prcVar);
                return;
            }
            if (!string2.equals("video/hevc") || mediaFormat.getByteBuffer("csd-0") == null) {
                return;
            }
            byte[] array = mediaFormat.getByteBuffer("csd-0").array();
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            for (int i9 = 0; i9 < array.length; i9++) {
                if (i8 == 3 && array[i9] == 1) {
                    if (i6 == -1) {
                        i6 = i9 - 3;
                    } else if (i7 == -1) {
                        i7 = i9 - 3;
                    } else if (i5 == -1) {
                        i5 = i9 - 3;
                    }
                }
                i8 = array[i9] == 0 ? i8 + 1 : 0;
            }
            byte[] bArr2 = new byte[i7 - 4];
            byte[] bArr3 = new byte[(i5 - i7) - 4];
            byte[] bArr4 = new byte[(array.length - i5) - 4];
            for (int i10 = 0; i10 < array.length; i10++) {
                if (i10 < i7) {
                    int i11 = i10 - 4;
                    if (i11 >= 0) {
                        bArr2[i11] = array[i10];
                    }
                } else if (i10 < i5) {
                    int i12 = (i10 - i7) - 4;
                    if (i12 >= 0) {
                        bArr3[i12] = array[i10];
                    }
                } else {
                    int i13 = (i10 - i5) - 4;
                    if (i13 >= 0) {
                        bArr4[i13] = array[i10];
                    }
                }
            }
            try {
                prc parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr2), ByteBuffer.wrap(bArr4), ByteBuffer.wrap(bArr3)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        prc prcVar2 = new prc("avc1");
        prcVar2.f = this.width;
        prcVar2.h = this.height;
        vd0 vd0Var = new vd0("avcC");
        wd0 wd0Var = new wd0();
        wd0Var.f = new ArrayList();
        wd0Var.g = new ArrayList();
        wd0Var.h = true;
        wd0Var.i = 1;
        wd0Var.j = 0;
        wd0Var.k = 0;
        wd0Var.l = new ArrayList();
        wd0Var.m = 63;
        wd0Var.n = 7;
        wd0Var.o = 31;
        wd0Var.p = 31;
        wd0Var.q = 31;
        vd0Var.a = wd0Var;
        if (mediaFormat.getByteBuffer("csd-0") != null) {
            ArrayList arrayList = new ArrayList();
            ByteBuffer byteBuffer = mediaFormat.getByteBuffer("csd-0");
            byteBuffer.position(4);
            bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            arrayList.add(bArr);
            ArrayList arrayList2 = new ArrayList();
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("csd-1");
            byteBuffer2.position(4);
            byte[] bArr5 = new byte[byteBuffer2.remaining()];
            byteBuffer2.get(bArr5);
            arrayList2.add(bArr5);
            kq1.s(bb4.c(vd0.h, vd0Var, vd0Var, arrayList));
            vd0Var.a.f = arrayList;
            kq1.s(bb4.c(vd0.n, vd0Var, vd0Var, arrayList2));
            vd0Var.a.g = arrayList2;
        } else {
            bArr = null;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                vd0Var.d(1);
            } else if (integer == 32) {
                vd0Var.d(2);
            } else if (integer == 4) {
                vd0Var.d(11);
            } else if (integer == 8) {
                vd0Var.d(12);
            } else if (integer == 16) {
                vd0Var.d(13);
            } else if (integer == 64) {
                vd0Var.d(21);
            } else if (integer == 128) {
                vd0Var.d(22);
            } else if (integer == 256) {
                vd0Var.d(3);
            } else if (integer == 512) {
                vd0Var.d(31);
            } else if (integer == 1024) {
                vd0Var.d(32);
            } else if (integer == 2048) {
                vd0Var.d(4);
            } else if (integer == 4096) {
                vd0Var.d(41);
            } else if (integer == 8192) {
                vd0Var.d(42);
            } else if (integer == 16384) {
                vd0Var.d(5);
            } else if (integer == 32768) {
                vd0Var.d(51);
            } else if (integer == 65536) {
                vd0Var.d(52);
            } else if (integer == 2) {
                vd0Var.d(27);
            }
        } else {
            vd0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                vd0Var.e(66);
            } else if (integer2 == 2) {
                vd0Var.e(77);
            } else if (integer2 == 4) {
                vd0Var.e(88);
            } else if (integer2 == 8) {
                vd0Var.e(100);
            } else if (integer2 == 16) {
                vd0Var.e(ru7.u1);
            } else if (integer2 == 32) {
                vd0Var.e(ru7.G1);
            } else if (integer2 == 64) {
                vd0Var.e(ru7.S3);
            }
        } else {
            vd0Var.e(100);
        }
        kq1.s(bb4.c(vd0.s, vd0Var, vd0Var, new Integer(-1)));
        vd0Var.a.j = -1;
        kq1.s(bb4.c(vd0.w, vd0Var, vd0Var, new Integer(-1)));
        vd0Var.a.k = -1;
        kq1.s(bb4.c(vd0.r, vd0Var, vd0Var, new Integer(-1)));
        vd0Var.a.i = -1;
        kq1.s(bb4.c(vd0.b, vd0Var, vd0Var, new Integer(1)));
        vd0Var.a.a = 1;
        kq1.s(bb4.c(vd0.f, vd0Var, vd0Var, new Integer(3)));
        vd0Var.a.e = 3;
        fj4 fj4Var = vd0.d;
        kq1.s(bb4.c(fj4Var, vd0Var, vd0Var, new Integer(0)));
        vd0Var.a.c = 0;
        if (bArr != null && bArr.length >= 4) {
            vd0Var.e(bArr[1] & 255);
            int i14 = bArr[2] & 255;
            kq1.s(bb4.c(fj4Var, vd0Var, vd0Var, new Integer(i14)));
            vd0Var.a.c = i14;
            vd0Var.d(bArr[3] & 255);
        }
        prcVar2.a(vd0Var);
        this.sampleDescriptionBox.a(prcVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$prepare$0(SamplePresentationTime samplePresentationTime, SamplePresentationTime samplePresentationTime2) {
        if (samplePresentationTime.presentationTime > samplePresentationTime2.presentationTime) {
            return 1;
        }
        return samplePresentationTime.presentationTime < samplePresentationTime2.presentationTime ? -1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0008, code lost:
    
        if ((r8.flags & 1) == 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addSample(long j, MediaCodec.BufferInfo bufferInfo) {
        boolean z = this.isAudio ? false : true;
        this.samples.add(new Sample(j, bufferInfo.size));
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList != null && z) {
            linkedList.add(Integer.valueOf(this.samples.size()));
        }
        ArrayList<SamplePresentationTime> arrayList = this.samplePresentationTimes;
        arrayList.add(new SamplePresentationTime(arrayList.size(), ((bufferInfo.presentationTimeUs * this.timeScale) + 500000) / 1000000));
    }

    public Date getCreationTime() {
        return this.creationTime;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getHandler() {
        return this.handler;
    }

    public int getHeight() {
        return this.height;
    }

    public long getLastFrameTimestamp() {
        return (((this.duration - this.sampleDurations[r2.length - 1]) * 1000000) - 500000) / this.timeScale;
    }

    public o3 getMediaHeaderBox() {
        return this.headerBox;
    }

    public int[] getSampleCompositions() {
        return this.sampleCompositions;
    }

    public j0a getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        return this.sampleDurations;
    }

    public ArrayList<Sample> getSamples() {
        return this.samples;
    }

    public long[] getSyncSamples() {
        LinkedList<Integer> linkedList = this.syncSamples;
        if (linkedList == null || linkedList.isEmpty()) {
            return null;
        }
        long[] jArr = new long[this.syncSamples.size()];
        for (int i = 0; i < this.syncSamples.size(); i++) {
            jArr[i] = this.syncSamples.get(i).intValue();
        }
        return jArr;
    }

    public int getTimeScale() {
        return this.timeScale;
    }

    public long getTrackId() {
        return this.trackId;
    }

    public float getVolume() {
        return this.volume;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isAudio() {
        return this.isAudio;
    }

    public void prepare() {
        int i;
        long j;
        long j2 = 0;
        this.duration = 0L;
        ArrayList arrayList = new ArrayList(this.samplePresentationTimes);
        Collections.sort(this.samplePresentationTimes, new a(false ? 1 : 0));
        this.sampleDurations = new long[this.samplePresentationTimes.size()];
        long j3 = Long.MAX_VALUE;
        long j4 = 0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            if (i2 >= this.samplePresentationTimes.size()) {
                break;
            }
            SamplePresentationTime samplePresentationTime = this.samplePresentationTimes.get(i2);
            long j5 = samplePresentationTime.presentationTime - j4;
            j4 = samplePresentationTime.presentationTime;
            this.sampleDurations[samplePresentationTime.index] = j5;
            if (samplePresentationTime.index != 0) {
                j = j2;
                this.duration += j5;
            } else {
                j = j2;
            }
            if (j5 > j && j5 < 2147483647L) {
                j3 = Math.min(j3, j5);
            }
            if (samplePresentationTime.index != i2) {
                z = true;
            }
            i2++;
            j2 = j;
            z = z;
        }
        long[] jArr = this.sampleDurations;
        if (jArr.length > 0) {
            jArr[0] = j3;
            this.duration += j3;
        }
        for (i = 1; i < arrayList.size(); i++) {
            ((SamplePresentationTime) arrayList.get(i)).dt = this.sampleDurations[i] + ((SamplePresentationTime) arrayList.get(i - 1)).dt;
        }
        if (z) {
            this.sampleCompositions = new int[this.samplePresentationTimes.size()];
            for (int i3 = 0; i3 < this.samplePresentationTimes.size(); i3++) {
                SamplePresentationTime samplePresentationTime2 = this.samplePresentationTimes.get(i3);
                this.sampleCompositions[samplePresentationTime2.index] = (int) (samplePresentationTime2.presentationTime - samplePresentationTime2.dt);
            }
        }
    }
}
