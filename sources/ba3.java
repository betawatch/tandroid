// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Trace;
import android.view.Surface;
import j$.util.Objects;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ba3 {
    public final MediaCodec.BufferInfo a;
    public final MediaFormat b;
    public final wo4 c;
    public final MediaCodec d;
    public final Surface e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final AtomicBoolean i;
    public wo4 j;
    public ByteBuffer k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;

    /* JADX WARN: Multi-variable type inference failed */
    public ba3(Context context, wo4 wo4Var, MediaFormat mediaFormat, String str, boolean z, Surface surface) {
        MediaCodec mediaCodec;
        this.c = wo4Var;
        this.b = mediaFormat;
        this.g = z;
        String str2 = wo4Var.t;
        str2.getClass();
        boolean m = ch7.m(str2);
        this.h = m;
        this.a = new MediaCodec.BufferInfo();
        this.l = -1;
        this.m = -1;
        this.i = new AtomicBoolean();
        t83.a(z, m);
        int i = Build.VERSION.SDK_INT;
        boolean z2 = false;
        Object[] objArr = i >= 31 && re.j(mediaFormat, "color-transfer-request", 0) == 3;
        Surface surface2 = null;
        try {
            mediaCodec = MediaCodec.createByCodecName(str);
        } catch (Exception e) {
            e = e;
            mediaCodec = null;
        }
        try {
            Trace.beginSection("configureCodec");
            mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, !z ? 1 : 0);
            Trace.endSection();
            if (objArr != false) {
                MediaFormat inputFormat = mediaCodec.getInputFormat();
                if (i >= 31 && re.j(inputFormat, "color-transfer-request", 0) == 3) {
                    z2 = true;
                }
                d7i.e("Tone-mapping requested but not supported by the decoder.", z2);
            }
            if (m && !z) {
                surface2 = mediaCodec.createInputSurface();
            }
            Trace.beginSection("startCodec");
            mediaCodec.start();
            Trace.endSection();
            this.d = mediaCodec;
            this.e = surface2;
            this.f = ojf.Q(context) ? 1 : 5;
        } catch (Exception e2) {
            e = e2;
            dog.c("DefaultCodec", "MediaCodec error", e);
            if (surface2 != null) {
                surface2.release();
            }
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw j74.c(e, ((e instanceof IOException) || (e instanceof MediaCodec.CodecException)) ? z ? 3001 : 4001 : e instanceof IllegalArgumentException ? z ? 3003 : 4003 : 1001, new s24(mediaFormat.toString(), str, this.h, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x034f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wo4 a(MediaFormat mediaFormat, boolean z, tg7 tg7Var) {
        String string;
        int i;
        int i2;
        nl2 nl2Var;
        int j;
        int j2;
        int j3;
        Object[] objArr;
        int i3;
        ByteBuffer byteBuffer;
        byte[] bArr;
        int i4;
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n(mediaFormat.getString("mime"));
        vo4Var.d = mediaFormat.getString("language");
        vo4Var.j = re.j(mediaFormat, "max-bitrate", -1);
        vo4Var.i = re.j(mediaFormat, "bitrate", -1);
        if (Objects.equals(mediaFormat.getString("mime"), "video/3gpp") && mediaFormat.containsKey("profile") && mediaFormat.containsKey("level")) {
            int integer = mediaFormat.getInteger("profile");
            byte[] bArr2 = dk2.a;
            int i5 = integer != 1 ? integer != 2 ? integer != 4 ? integer != 8 ? integer != 16 ? integer != 32 ? integer != 64 ? integer != 128 ? integer != 256 ? -1 : 8 : 7 : 6 : 5 : 4 : 3 : 2 : 1 : 0;
            int integer2 = mediaFormat.getInteger("level");
            int i6 = integer2 != 1 ? integer2 != 2 ? integer2 != 4 ? integer2 != 8 ? integer2 != 16 ? integer2 != 32 ? integer2 != 64 ? integer2 != 128 ? -1 : 70 : 60 : 50 : 45 : 40 : 30 : 20 : 10;
            String str = ojf.a;
            Locale locale = Locale.US;
            string = b50.h(i5, i6, "s263.", ".");
        } else if (Objects.equals(mediaFormat.getString("mime"), "video/dolby-vision") && mediaFormat.containsKey("profile")) {
            int j4 = re.j(mediaFormat, "level", -1);
            if (j4 == -1) {
                int j5 = re.j(mediaFormat, "width", -1);
                int j6 = re.j(mediaFormat, "height", -1);
                float i7 = re.i(mediaFormat);
                byte[] bArr3 = dk2.a;
                int max = Math.max(j5, j6);
                d7i.q(max <= 7680);
                float f = j5 * j6 * i7;
                j4 = max <= 1280 ? f <= 2.21184E7f ? 1 : 2 : (max > 1920 || f > 4.97664E7f) ? (max > 2560 || f > 6.2208E7f) ? max <= 3840 ? f <= 1.24416E8f ? 16 : f <= 1.990656E8f ? 32 : f <= 2.48832E8f ? 64 : f <= 3.981312E8f ? 128 : f <= 4.97664E8f ? 256 : 512 : max <= 7680 ? f <= 9.95328E8f ? 1024 : 2048 : -1 : 8 : 4;
            }
            int integer3 = mediaFormat.getInteger("profile");
            byte[] bArr4 = dk2.a;
            if (integer3 == 1) {
                i = 0;
            } else if (integer3 == 2) {
                i = 1;
            } else if (integer3 == 4) {
                i = 2;
            } else if (integer3 == 8) {
                i = 3;
            } else if (integer3 == 16) {
                i = 4;
            } else if (integer3 == 32) {
                i = 5;
            } else if (integer3 == 64) {
                i = 6;
            } else if (integer3 == 128) {
                i = 7;
            } else if (integer3 == 256) {
                i = 8;
            } else if (integer3 == 512) {
                i = 9;
            } else {
                if (integer3 != 1024) {
                    ld6.l(dja.j(integer3, "Unknown Dolby Vision profile: "));
                    return null;
                }
                i = 10;
            }
            if (j4 == 1) {
                i2 = 1;
            } else if (j4 != 2) {
                switch (j4) {
                    case 4:
                        i2 = 3;
                        break;
                    case 8:
                        i2 = 4;
                        break;
                    case 16:
                        i2 = 5;
                        break;
                    case 32:
                        i2 = 6;
                        break;
                    case 64:
                        i2 = 7;
                        break;
                    case 128:
                        i2 = 8;
                        break;
                    case 256:
                        i2 = 9;
                        break;
                    case 512:
                        i2 = 10;
                        break;
                    case 1024:
                        i2 = 11;
                        break;
                    case 2048:
                        i2 = 12;
                        break;
                    case TLObject.FLAG_12 /* 4096 */:
                        i2 = 13;
                        break;
                    default:
                        ld6.l(dja.j(j4, "Unknown Dolby Vision level: "));
                        return null;
                }
            } else {
                i2 = 2;
            }
            if (i > 9) {
                Object[] objArr2 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str2 = ojf.a;
                string = String.format(Locale.US, "dvh1.%02d.%02d", objArr2);
            } else if (i > 8) {
                Object[] objArr3 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str3 = ojf.a;
                string = String.format(Locale.US, "dvav.%02d.%02d", objArr3);
            } else {
                Object[] objArr4 = {Integer.valueOf(i), Integer.valueOf(i2)};
                String str4 = ojf.a;
                string = String.format(Locale.US, "dvhe.%02d.%02d", objArr4);
            }
        } else {
            string = mediaFormat.getString("codecs-string");
        }
        vo4Var.k = string;
        float i8 = re.i(mediaFormat);
        if (i8 <= 0.0f) {
            i8 = -1.0f;
        }
        vo4Var.a(i8);
        vo4Var.z = re.j(mediaFormat, "width", -1);
        vo4Var.A = re.j(mediaFormat, "height", -1);
        vo4Var.H = (mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) ? mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height") : 1.0f;
        vo4Var.t = re.j(mediaFormat, "max-input-size", -1);
        int i9 = 0;
        vo4Var.F = re.j(mediaFormat, "rotation-degrees", 0);
        if (Build.VERSION.SDK_INT >= 24) {
            int j7 = re.j(mediaFormat, "color-standard", -1);
            int j8 = re.j(mediaFormat, "color-range", -1);
            int j9 = re.j(mediaFormat, "color-transfer", -1);
            ByteBuffer byteBuffer2 = mediaFormat.getByteBuffer("hdr-static-info");
            if (byteBuffer2 != null) {
                byte[] bArr5 = new byte[byteBuffer2.remaining()];
                byteBuffer2.get(bArr5);
                bArr = bArr5;
            } else {
                bArr = null;
            }
            if (j7 == 2 || j7 == 1 || j7 == 6) {
                i4 = -1;
            } else {
                i4 = -1;
                if (j7 != -1) {
                    j7 = -1;
                }
            }
            if (j8 != 2 && j8 != 1 && j8 != i4) {
                j8 = i4;
            }
            if (j9 != 1 && j9 != 3 && j9 != 2 && j9 != 6 && j9 != 7 && j9 != i4) {
                j9 = i4;
            }
            if (j7 != i4 || j8 != i4 || j9 != i4 || bArr != null) {
                nl2Var = new nl2(j7, j8, j9, bArr, -1, -1);
                vo4Var.K = nl2Var;
                vo4Var.O = re.j(mediaFormat, "sample-rate", -1);
                j = re.j(mediaFormat, "exo-pcm-encoding-int", -1);
                if (j == -1) {
                    j = re.j(mediaFormat, "pcm-encoding", -1);
                }
                vo4Var.P = j;
                j2 = re.j(mediaFormat, "channel-count", -1);
                j3 = re.j(mediaFormat, "channel-mask", -1);
                if (j2 != -1 && j3 != -1 && Integer.bitCount(j3) != j2) {
                    j3 = -1;
                }
                vo4Var.M = j2;
                vo4Var.N = j3;
                inh.b(4, "initialCapacity");
                objArr = new Object[4];
                i3 = 0;
                while (true) {
                    byteBuffer = mediaFormat.getByteBuffer("csd-" + i9);
                    if (byteBuffer != null) {
                        vo4Var.v = xp5.o(i3, objArr);
                        if (mediaFormat.containsKey("track-id")) {
                            vo4Var.a = Integer.toString(mediaFormat.getInteger("track-id"));
                        }
                        wo4 wo4Var = new wo4(vo4Var);
                        vo4 a = wo4Var.a();
                        a.l = tg7Var;
                        if (z && wo4Var.Q == -1 && Objects.equals(wo4Var.t, "audio/raw")) {
                            a.P = 2;
                        }
                        return new wo4(a);
                    }
                    byte[] bArr6 = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr6);
                    byteBuffer.rewind();
                    int i10 = i3 + 1;
                    int b = sp5.b(objArr.length, i10);
                    if (b > objArr.length) {
                        objArr = Arrays.copyOf(objArr, b);
                    }
                    objArr[i3] = bArr6;
                    i9++;
                    i3 = i10;
                }
            }
        }
        nl2Var = null;
        vo4Var.K = nl2Var;
        vo4Var.O = re.j(mediaFormat, "sample-rate", -1);
        j = re.j(mediaFormat, "exo-pcm-encoding-int", -1);
        if (j == -1) {
        }
        vo4Var.P = j;
        j2 = re.j(mediaFormat, "channel-count", -1);
        j3 = re.j(mediaFormat, "channel-mask", -1);
        if (j2 != -1) {
            j3 = -1;
        }
        vo4Var.M = j2;
        vo4Var.N = j3;
        inh.b(4, "initialCapacity");
        objArr = new Object[4];
        i3 = 0;
        while (true) {
            byteBuffer = mediaFormat.getByteBuffer("csd-" + i9);
            if (byteBuffer != null) {
            }
            objArr[i3] = bArr6;
            i9++;
            i3 = i10;
        }
    }

    public final j74 b(RuntimeException runtimeException) {
        boolean z = this.g;
        return j74.c(runtimeException, z ? 3002 : 4002, new s24(this.b.toString(), c(), this.h, z));
    }

    public final String c() {
        int i = Build.VERSION.SDK_INT;
        MediaCodec mediaCodec = this.d;
        return i >= 29 ? re.f(mediaCodec) : mediaCodec.getName();
    }

    public final ByteBuffer d() {
        if (!g(true)) {
            return null;
        }
        long j = this.a.presentationTimeUs;
        t83.a(this.g, this.h);
        return this.k;
    }

    public final boolean e() {
        return this.o && this.m == -1;
    }

    public final boolean f(d93 d93Var) {
        MediaCodec mediaCodec = this.d;
        if (this.n) {
            return false;
        }
        if (this.l < 0) {
            try {
                int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                this.l = dequeueInputBuffer;
                if (dequeueInputBuffer < 0) {
                    return false;
                }
                try {
                    d93Var.c = mediaCodec.getInputBuffer(dequeueInputBuffer);
                    d93Var.clear();
                } catch (RuntimeException e) {
                    dog.c("DefaultCodec", "MediaCodec error", e);
                    throw b(e);
                }
            } catch (RuntimeException e2) {
                dog.c("DefaultCodec", "MediaCodec error", e2);
                throw b(e2);
            }
        }
        d93Var.c.getClass();
        return true;
    }

    public final boolean g(boolean z) {
        MediaCodec mediaCodec = this.d;
        MediaCodec.BufferInfo bufferInfo = this.a;
        if (this.m < 0) {
            if (!this.o) {
                try {
                    int dequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                    this.m = dequeueOutputBuffer;
                    boolean z2 = this.h;
                    boolean z3 = this.g;
                    if (dequeueOutputBuffer >= 0) {
                        int i = bufferInfo.flags;
                        if ((i & 4) != 0) {
                            this.o = true;
                            t83.a(z3, z2);
                            if (bufferInfo.size == 0) {
                                j();
                                return false;
                            }
                            i = bufferInfo.flags & (-5);
                            bufferInfo.flags = i;
                        }
                        if ((i & 2) != 0) {
                            j();
                            return false;
                        }
                        if (z) {
                            try {
                                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(this.m);
                                outputBuffer.getClass();
                                this.k = outputBuffer;
                                outputBuffer.position(bufferInfo.offset);
                                this.k.limit(bufferInfo.offset + bufferInfo.size);
                                return true;
                            } catch (RuntimeException e) {
                                dog.c("DefaultCodec", "MediaCodec error", e);
                                throw b(e);
                            }
                        }
                    } else if (dequeueOutputBuffer == -2) {
                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                        wo4 wo4Var = this.c;
                        this.j = a(outputFormat, z3, wo4Var.m);
                        if (z3) {
                            if (Objects.equals(wo4Var.t, "audio/raw")) {
                                vo4 a = this.j.a();
                                a.M = wo4Var.N;
                                a.P = wo4Var.Q;
                                this.j = new wo4(a);
                            }
                        } else if (z2) {
                            this.i.set(true);
                        } else if (Objects.equals(c(), "c2.android.aac.encoder")) {
                            vo4 a2 = this.j.a();
                            a2.Q = 1600;
                            this.j = new wo4(a2);
                        }
                        long j = bufferInfo.presentationTimeUs;
                        t83.a(z3, z2);
                    }
                } catch (RuntimeException e2) {
                    dog.c("DefaultCodec", "MediaCodec error", e2);
                    throw b(e2);
                }
            }
            return false;
        }
        return true;
    }

    public final void h(d93 d93Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        boolean z = true;
        d7i.p("Input buffer can not be queued after the input stream has ended.", !this.n);
        ByteBuffer byteBuffer = d93Var.c;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            i = 0;
            i2 = 0;
        } else {
            i = d93Var.c.position();
            i2 = d93Var.c.remaining();
        }
        long j2 = d93Var.e;
        boolean isEndOfStream = d93Var.isEndOfStream();
        boolean z2 = this.h;
        boolean z3 = this.g;
        if (isEndOfStream) {
            this.n = true;
            t83.a(z3, z2);
            if (z3) {
                ByteBuffer byteBuffer2 = d93Var.c;
                if (byteBuffer2 != null && byteBuffer2.hasRemaining()) {
                    z = false;
                }
                d7i.q(z);
                j2 = 0;
                i3 = 0;
                i5 = 0;
            } else {
                i3 = i;
                i5 = i2;
            }
            j = j2;
            i4 = 4;
        } else {
            i3 = i;
            i4 = 0;
            i5 = i2;
            j = j2;
        }
        try {
            this.d.queueInputBuffer(this.l, i3, i5, j, i4);
            t83.a(z3, z2);
            this.l = -1;
            d93Var.c = null;
        } catch (RuntimeException e) {
            dog.c("DefaultCodec", "MediaCodec error", e);
            throw b(e);
        }
    }

    public final void i() {
        this.k = null;
        Surface surface = this.e;
        if (surface != null) {
            surface.release();
        }
        this.d.release();
    }

    public final void j() {
        MediaCodec.BufferInfo bufferInfo = this.a;
        bufferInfo.getClass();
        k(bufferInfo.presentationTimeUs, false);
    }

    public final void k(long j, boolean z) {
        this.k = null;
        try {
            MediaCodec mediaCodec = this.d;
            int i = this.m;
            if (z) {
                mediaCodec.releaseOutputBuffer(i, j * 1000);
                t83.a(this.g, this.h);
            } else {
                mediaCodec.releaseOutputBuffer(i, false);
            }
            this.m = -1;
        } catch (RuntimeException e) {
            dog.c("DefaultCodec", "MediaCodec error", e);
            throw b(e);
        }
    }
}
