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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class Track {
    private static Map<Integer, Integer> samplingFrequencyIndexMap;
    private String handler;
    private o3 headerBox;
    private int height;
    private boolean isAudio;
    private int[] sampleCompositions;
    private w9a sampleDescriptionBox;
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
    /* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        samplingFrequencyIndexMap.put(Integer.valueOf(rf1.AUDIO_CONTENT_SAMPLING_RATE), 8);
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
            this.headerBox = new t6b("smhd");
            this.sampleDescriptionBox = new w9a();
            j60 j60Var = new j60("mp4a");
            j60Var.f = mediaFormat.getInteger("channel-count");
            j60Var.n = mediaFormat.getInteger("sample-rate");
            j60Var.h = (byte) 16;
            vz3 vz3Var = new vz3("esds");
            uz3 uz3Var = new uz3();
            uz3Var.i = 0;
            uz3Var.o = new ArrayList();
            uz3Var.d = 0;
            z8a z8aVar = new z8a();
            z8aVar.d = 2;
            uz3Var.n = z8aVar;
            String string = mediaFormat.containsKey("mime") ? mediaFormat.getString("mime") : "audio/mp4-latm";
            ve3 ve3Var = new ve3();
            ve3Var.k = new ArrayList();
            if ("audio/mpeg".equals(string)) {
                ve3Var.d = v28.p1;
            } else {
                ve3Var.d = 64;
            }
            ve3Var.e = 5;
            ve3Var.g = 1536;
            if (mediaFormat.containsKey("max-bitrate")) {
                ve3Var.h = mediaFormat.getInteger("max-bitrate");
            } else {
                ve3Var.h = 96000L;
            }
            ve3Var.i = this.timeScale;
            s60 s60Var = new s60();
            s60Var.e = 2;
            s60Var.f = samplingFrequencyIndexMap.get(Integer.valueOf((int) j60Var.n)).intValue();
            s60Var.h = j60Var.f;
            ve3Var.j = s60Var;
            uz3Var.m = ve3Var;
            ByteBuffer allocate = ByteBuffer.allocate(uz3Var.c());
            odf.f(3, allocate);
            allocate.put((byte) ((uz3Var.c() - 2) & v28.d4));
            odf.d(uz3Var.d, allocate);
            allocate.put((byte) (((uz3Var.e << 7) | (uz3Var.f << 6) | (uz3Var.g << 5) | (uz3Var.h & 31)) & v28.d4));
            if (uz3Var.e > 0) {
                odf.d(uz3Var.k, allocate);
            }
            if (uz3Var.f > 0) {
                allocate.put((byte) (uz3Var.i & v28.d4));
                allocate.put(ypf.a(uz3Var.j));
                i2 = 0;
                allocate.put((byte) 0);
            } else {
                i2 = 0;
            }
            if (uz3Var.g > 0) {
                odf.d(uz3Var.l, allocate);
            }
            ve3 ve3Var2 = uz3Var.m;
            s60 s60Var2 = ve3Var2.j;
            if (s60Var2 == null) {
                i3 = i2;
            } else {
                if (s60Var2.e != 2) {
                    bid.c("can't serialize that yet");
                    throw null;
                }
                i3 = 4;
            }
            ByteBuffer allocate2 = ByteBuffer.allocate(i3 + 15);
            odf.f(4, allocate2);
            s60 s60Var3 = ve3Var2.j;
            if (s60Var3 == null) {
                i4 = i2;
            } else {
                if (s60Var3.e != 2) {
                    bid.c("can't serialize that yet");
                    throw null;
                }
                i4 = 4;
            }
            allocate2.put((byte) ((i4 + 13) & v28.d4));
            allocate2.put((byte) (ve3Var2.d & v28.d4));
            allocate2.put((byte) (((ve3Var2.e << 2) | (ve3Var2.f << 1) | 1) & v28.d4));
            odf.e(ve3Var2.g, allocate2);
            allocate2.putInt((int) ve3Var2.h);
            allocate2.putInt((int) ve3Var2.i);
            s60 s60Var4 = ve3Var2.j;
            if (s60Var4 != null) {
                if (s60Var4.e != 2) {
                    bid.c("can't serialize that yet");
                    throw null;
                }
                ByteBuffer allocate3 = ByteBuffer.allocate(4);
                odf.f(5, allocate3);
                if (s60Var4.e != 2) {
                    bid.c("can't serialize that yet");
                    throw null;
                }
                allocate3.put((byte) 2);
                v68 v68Var = new v68(allocate3, (byte) 2);
                v68Var.c(s60Var4.e, 5);
                v68Var.c(s60Var4.f, 4);
                if (s60Var4.f == 15) {
                    bid.c("can't serialize that yet");
                    throw null;
                }
                v68Var.c(s60Var4.h, 4);
                allocate2.put(allocate3.array());
            }
            z8a z8aVar2 = uz3Var.n;
            z8aVar2.getClass();
            ByteBuffer allocate4 = ByteBuffer.allocate(3);
            odf.f(6, allocate4);
            allocate4.put((byte) 1);
            allocate4.put((byte) (z8aVar2.d & v28.d4));
            allocate.put(allocate2.array());
            allocate.put(allocate4.array());
            bs1.q(hg4.c(e2.h, vz3Var, vz3Var, allocate));
            vz3Var.e = allocate;
            j60Var.a(vz3Var);
            this.sampleDescriptionBox.a(j60Var);
            return;
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        this.timeScale = 90000;
        this.syncSamples = new LinkedList<>();
        this.handler = "vide";
        f0d f0dVar = new f0d("vmhd");
        f0dVar.e = 0;
        f0dVar.f = new int[3];
        f0dVar.g(1);
        this.headerBox = f0dVar;
        this.sampleDescriptionBox = new w9a();
        String string2 = mediaFormat.getString("mime");
        if (!string2.equals("video/avc")) {
            if (string2.equals("video/mp4v")) {
                b5d b5dVar = new b5d("mp4v");
                b5dVar.f = this.width;
                b5dVar.h = this.height;
                this.sampleDescriptionBox.a(b5dVar);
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
                b5d parseFromCsd = HevcDecoderConfigurationRecord.parseFromCsd(Arrays.asList(ByteBuffer.wrap(bArr2), ByteBuffer.wrap(bArr4), ByteBuffer.wrap(bArr3)));
                parseFromCsd.f = this.width;
                parseFromCsd.h = this.height;
                this.sampleDescriptionBox.a(parseFromCsd);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
        b5d b5dVar2 = new b5d("avc1");
        b5dVar2.f = this.width;
        b5dVar2.h = this.height;
        hf0 hf0Var = new hf0("avcC");
        if0 if0Var = new if0();
        if0Var.f = new ArrayList();
        if0Var.g = new ArrayList();
        if0Var.h = true;
        if0Var.i = 1;
        if0Var.j = 0;
        if0Var.k = 0;
        if0Var.l = new ArrayList();
        if0Var.m = 63;
        if0Var.n = 7;
        if0Var.o = 31;
        if0Var.p = 31;
        if0Var.q = 31;
        hf0Var.a = if0Var;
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
            bs1.q(hg4.c(hf0.h, hf0Var, hf0Var, arrayList));
            hf0Var.a.f = arrayList;
            bs1.q(hg4.c(hf0.n, hf0Var, hf0Var, arrayList2));
            hf0Var.a.g = arrayList2;
        } else {
            bArr = null;
        }
        if (mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("level");
            if (integer == 1) {
                hf0Var.d(1);
            } else if (integer == 32) {
                hf0Var.d(2);
            } else if (integer == 4) {
                hf0Var.d(11);
            } else if (integer == 8) {
                hf0Var.d(12);
            } else if (integer == 16) {
                hf0Var.d(13);
            } else if (integer == 64) {
                hf0Var.d(21);
            } else if (integer == 128) {
                hf0Var.d(22);
            } else if (integer == 256) {
                hf0Var.d(3);
            } else if (integer == 512) {
                hf0Var.d(31);
            } else if (integer == 1024) {
                hf0Var.d(32);
            } else if (integer == 2048) {
                hf0Var.d(4);
            } else if (integer == 4096) {
                hf0Var.d(41);
            } else if (integer == 8192) {
                hf0Var.d(42);
            } else if (integer == 16384) {
                hf0Var.d(5);
            } else if (integer == 32768) {
                hf0Var.d(51);
            } else if (integer == 65536) {
                hf0Var.d(52);
            } else if (integer == 2) {
                hf0Var.d(27);
            }
        } else {
            hf0Var.d(13);
        }
        if (mediaFormat.containsKey("profile")) {
            int integer2 = mediaFormat.getInteger("profile");
            if (integer2 == 1) {
                hf0Var.e(66);
            } else if (integer2 == 2) {
                hf0Var.e(77);
            } else if (integer2 == 4) {
                hf0Var.e(88);
            } else if (integer2 == 8) {
                hf0Var.e(100);
            } else if (integer2 == 16) {
                hf0Var.e(v28.u1);
            } else if (integer2 == 32) {
                hf0Var.e(v28.G1);
            } else if (integer2 == 64) {
                hf0Var.e(v28.S3);
            }
        } else {
            hf0Var.e(100);
        }
        bs1.q(hg4.c(hf0.s, hf0Var, hf0Var, new Integer(-1)));
        hf0Var.a.j = -1;
        bs1.q(hg4.c(hf0.w, hf0Var, hf0Var, new Integer(-1)));
        hf0Var.a.k = -1;
        bs1.q(hg4.c(hf0.r, hf0Var, hf0Var, new Integer(-1)));
        hf0Var.a.i = -1;
        bs1.q(hg4.c(hf0.b, hf0Var, hf0Var, new Integer(1)));
        hf0Var.a.a = 1;
        bs1.q(hg4.c(hf0.f, hf0Var, hf0Var, new Integer(3)));
        hf0Var.a.e = 3;
        sp4 sp4Var = hf0.d;
        bs1.q(hg4.c(sp4Var, hf0Var, hf0Var, new Integer(0)));
        hf0Var.a.c = 0;
        if (bArr != null && bArr.length >= 4) {
            hf0Var.e(bArr[1] & 255);
            int i14 = bArr[2] & 255;
            bs1.q(hg4.c(sp4Var, hf0Var, hf0Var, new Integer(i14)));
            hf0Var.a.c = i14;
            hf0Var.d(bArr[3] & 255);
        }
        b5dVar2.a(hf0Var);
        this.sampleDescriptionBox.a(b5dVar2);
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

    public w9a getSampleDescriptionBox() {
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
