// default package

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class fs6 extends ls6 implements cs6 {
    public final Context a1;
    public final jj2 b1;
    public final f50 c1;
    public final bo6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public sr4 i1;
    public sr4 j1;
    public long k1;
    public boolean l1;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public int p1;
    public boolean q1;
    public long r1;
    public long s1;
    public boolean t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs6(Context context, ds6 ds6Var, Handler handler, v84 v84Var, f50 f50Var) {
        super(context.getApplicationContext(), 1, ds6Var);
        bo6 bo6Var = Build.VERSION.SDK_INT >= 35 ? new bo6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = f50Var;
        this.d1 = bo6Var;
        this.p1 = -1000;
        this.b1 = new jj2(handler, v84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static dh9 L0(sr4 sr4Var, boolean z, f50 f50Var) {
        if (sr4Var.t == null) {
            zt5 zt5Var = bu5.b;
            return dh9.e;
        }
        if (((qc3) f50Var).j(sr4Var) != 0) {
            List e = rs6.e("audio/raw", false, false);
            is6 is6Var = e.isEmpty() ? null : (is6) e.get(0);
            if (is6Var != null) {
                return bu5.u(is6Var);
            }
        }
        return rs6.g(sr4Var, z, false);
    }

    @Override // ls6
    public final boolean E0(sr4 sr4Var) {
        ki9 ki9Var = this.d;
        ki9Var.getClass();
        if (ki9Var.a != 0) {
            int J0 = J0(sr4Var);
            if ((J0 & 512) != 0) {
                ki9 ki9Var2 = this.d;
                ki9Var2.getClass();
                if (ki9Var2.a == 2 || (J0 & 1024) != 0 || (sr4Var.R == 0 && sr4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((qc3) this.c1).j(sr4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (is6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // ls6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(sr4 sr4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = xz6.a(1, 0, 0, 0);
        if (!tl7.i(sr4Var.t)) {
            return xz6.a(0, 0, 0, 0);
        }
        int i2 = sr4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        f50 f50Var = this.c1;
        if (z4) {
            if (z3) {
                List e = rs6.e("audio/raw", false, false);
            }
            i = J0(sr4Var);
            if (((qc3) f50Var).j(sr4Var) != 0) {
                return xz6.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(sr4Var.t) || ((qc3) f50Var).j(sr4Var) != 0) {
                if (((qc3) f50Var).j(nkc.G(2, sr4Var.N, sr4Var.P)) != 0) {
                    dh9 L0 = L0(sr4Var, false, f50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return xz6.a(2, 0, 0, 0);
                        }
                        is6 is6Var = (is6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = is6Var.e(context, sr4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                is6 is6Var2 = (is6) L0.get(i4);
                                if (is6Var2.e(context, sr4Var)) {
                                    z = false;
                                    is6Var = is6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && is6Var.f(sr4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (is6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(sr4Var.t)) {
        }
        if (((qc3) f50Var).j(nkc.G(2, sr4Var.N, sr4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(sr4 sr4Var) {
        s10 a;
        qc3 qc3Var = (qc3) this.c1;
        if (qc3Var.a0) {
            a = s10.d;
        } else {
            w10 b = ((u50) qc3Var.r).b(qc3Var.i(sr4Var));
            r10 r10Var = new r10();
            r10Var.a = b.a;
            r10Var.b = b.b;
            r10Var.c = b.c;
            a = r10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(is6 is6Var, sr4 sr4Var) {
        if ("OMX.google.raw.decoder".equals(is6Var.a) && Build.VERSION.SDK_INT == 23 && !nkc.Q(this.a1)) {
            return -1;
        }
        return sr4Var.u;
    }

    @Override // ls6
    public dc3 M(is6 is6Var, sr4 sr4Var, sr4 sr4Var2, boolean z) {
        dc3 b = is6Var.b(sr4Var, sr4Var2);
        int i = b.e;
        if (this.X == null && E0(sr4Var2)) {
            i |= 32768;
        }
        if (K0(is6Var, sr4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new dc3(is6Var.a, sr4Var, sr4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((qc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // ls6
    public final ArrayList W(sr4 sr4Var, boolean z) {
        dh9 L0 = L0(sr4Var, z, this.c1);
        HashMap hashMap = rs6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ms6(this.a1, sr4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // ls6
    public final long X(long j, long j2, boolean z) {
        qc3 qc3Var = (qc3) this.c1;
        boolean z2 = qc3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = qc3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.K0) {
            return 1000000L;
        }
        return 10000L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d8, code lost:
    
        if ("AXON 7 mini".equals(r7) == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014d  */
    @Override // ls6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dq Z(is6 is6Var, sr4 sr4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        sr4[] sr4VarArr = this.s;
        sr4VarArr.getClass();
        int K0 = K0(is6Var, sr4Var);
        String str2 = is6Var.a;
        int i2 = 0;
        if (sr4VarArr.length != 1) {
            for (sr4 sr4Var2 : sr4VarArr) {
                if (is6Var.b(sr4Var, sr4Var2).d != 0) {
                    K0 = Math.max(K0, K0(is6Var, sr4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = ny6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = is6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = sr4Var.N;
                str = sr4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = sr4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                n2f.b(mediaFormat, sr4Var.w);
                n2f.a(mediaFormat, "max-input-size", i4);
                mediaFormat.setInteger("priority", 0);
                if (f != -1.0f) {
                    if (i3 == 23) {
                        String str5 = Build.MODEL;
                        if (!"ZTE B2017G".equals(str5)) {
                        }
                    }
                    mediaFormat.setFloat("operating-rate", f);
                }
                if ("audio/ac4".equals(str)) {
                    Pair b = rm2.b(sr4Var);
                    if (b != null) {
                        n2f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        n2f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                f50 f50Var = this.c1;
                if (i3 >= 24) {
                    if (((qc3) f50Var).j(nkc.G(4, sr4Var.N, i6)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i3 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i3 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.p1));
                }
                if (Objects.equals(str, "audio/iamf")) {
                    a20 a20Var = ((qc3) f50Var).r;
                    a10 a10Var = a20Var instanceof u50 ? ((u50) a20Var).g : null;
                    int i7 = 12;
                    if (a10Var == null) {
                        hod.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        nu5 nu5Var = zq5.a;
                        bu5 bu5Var = a10Var.d;
                        int size = bu5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = bu5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (zq5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            bu5 bu5Var2 = a10Var.c;
                            int size2 = bu5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = bu5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (zq5.a.contains(num2)) {
                                    i2 = intValue;
                                    break;
                                }
                            }
                            if (i2 != 0) {
                                i7 = i2;
                            }
                        }
                        int bitCount = Integer.bitCount(i7);
                        mediaFormat.setInteger("channel-mask", i7);
                        mediaFormat.setInteger("max-output-channel-count", bitCount);
                    }
                }
                K(mediaFormat);
                this.j1 = ("audio/raw".equals(is6Var.b) || "audio/raw".equals(str)) ? null : sr4Var;
                return new dq(is6Var, mediaFormat, sr4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = is6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = sr4Var.N;
        str = sr4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = sr4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        n2f.b(mediaFormat2, sr4Var.w);
        n2f.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        f50 f50Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(is6Var.b) || "audio/raw".equals(str)) ? null : sr4Var;
        return new dq(is6Var, mediaFormat2, sr4Var, null, mediaCrypto, this.d1);
    }

    @Override // ls6
    public final void a0(zb3 zb3Var) {
        sr4 sr4Var;
        mj2 mj2Var;
        if (Build.VERSION.SDK_INT < 29 || (sr4Var = zb3Var.a) == null || !Objects.equals(sr4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = zb3Var.f;
        byteBuffer.getClass();
        sr4 sr4Var2 = zb3Var.a;
        sr4Var2.getClass();
        int i = sr4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            qc3 qc3Var = (qc3) this.c1;
            s50 s50Var = qc3Var.t;
            if (s50Var == null || !s50Var.c() || (mj2Var = qc3Var.p) == null || !((z10) mj2Var.e).k) {
                return;
            }
            qc3Var.t.d(i, i2);
        }
    }

    @Override // cs6
    public final void c(fn8 fn8Var) {
        ((qc3) this.c1).C(fn8Var);
    }

    @Override // ls6, ei0, co8
    public final void d(int i, Object obj) {
        bo6 bo6Var;
        f50 f50Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            qc3 qc3Var = (qc3) f50Var;
            if (qc3Var.K != floatValue) {
                qc3Var.K = floatValue;
                if (qc3Var.p()) {
                    qc3Var.t.a.setVolume(qc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            x00 x00Var = (x00) obj;
            x00Var.getClass();
            qc3 qc3Var2 = (qc3) f50Var;
            if (qc3Var2.u.equals(x00Var)) {
                return;
            }
            qc3Var2.u = x00Var;
            if (qc3Var2.Y) {
                return;
            }
            qc3Var2.v();
            return;
        }
        if (i == 6) {
            dc0 dc0Var = (dc0) obj;
            dc0Var.getClass();
            ((qc3) f50Var).A(dc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            qc3 qc3Var3 = (qc3) f50Var;
            qc3Var3.W = audioDeviceInfo;
            s50 s50Var = qc3Var3.t;
            if (s50Var != null) {
                s50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            es6 es6Var = this.c0;
            if (es6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            es6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            qc3 qc3Var4 = (qc3) f50Var;
            qc3Var4.y = ((Boolean) obj).booleanValue();
            pc3 pc3Var = new pc3(qc3Var4.E() ? fn8.d : qc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (qc3Var4.p()) {
                qc3Var4.v = pc3Var;
                return;
            } else {
                qc3Var4.w = pc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((qc3) f50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (bo6Var = this.d1) == null) {
                return;
            }
            bo6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((qc3) f50Var).y((a20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        qc3 qc3Var5 = (qc3) f50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (qc3Var5.X != intValue2) {
            qc3Var5.X = intValue2;
            qc3Var5.v();
        }
    }

    @Override // ls6
    public final void g0(Exception exc) {
        hod.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 0));
        }
    }

    @Override // ls6
    public final void h0(long j, long j2, String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new v40((Object) jj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // ei0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // ls6
    public final void i0(pm2 pm2Var) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new d40(jj2Var, pm2Var, (byte) 3));
        }
    }

    @Override // cs6
    public final fn8 j() {
        return ((qc3) this.c1).x;
    }

    @Override // ls6
    public final void j0(String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new d40(jj2Var, str, (byte) 2));
        }
    }

    @Override // cs6
    public final long k() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // ls6
    public final dc3 k0(bq4 bq4Var) {
        sr4 sr4Var = (sr4) bq4Var.c;
        sr4Var.getClass();
        this.i1 = sr4Var;
        dc3 k0 = super.k0(bq4Var);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new kx6((Object) jj2Var, (Object) sr4Var, (Object) k0, (byte) 12));
        }
        return k0;
    }

    @Override // cs6
    public final boolean l() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // ls6
    public final void l0(sr4 sr4Var, MediaFormat mediaFormat) {
        int integer;
        sr4 sr4Var2 = this.j1;
        xt5 xt5Var = null;
        if (sr4Var2 != null) {
            sr4Var = sr4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = sr4Var.t;
            int i = sr4Var.N;
            int F = "audio/raw".equals(str) ? sr4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? nkc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = sr4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            rr4 rr4Var = new rr4();
            rr4Var.s = tl7.n("audio/raw");
            rr4Var.P = F;
            rr4Var.Q = sr4Var.R;
            rr4Var.R = sr4Var.S;
            rr4Var.l = sr4Var.m;
            rr4Var.a = sr4Var.a;
            rr4Var.b = sr4Var.b;
            rr4Var.c = bu5.q(sr4Var.c);
            rr4Var.d = sr4Var.d;
            rr4Var.e = sr4Var.e;
            rr4Var.f = sr4Var.f;
            rr4Var.M = integer2;
            rr4Var.N = i2;
            rr4Var.O = mediaFormat.getInteger("sample-rate");
            sr4Var = new sr4(rr4Var);
            boolean z = this.g1;
            int i3 = sr4Var.N;
            if (z && i3 == 6 && i < 6) {
                g5f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            k47.b("cannot store more than MAX_VALUE elements");
                            return;
                        }
                        int i7 = length + (length >> 1) + 1;
                        if (i7 < i6) {
                            i7 = Integer.highestOneBit(i5) << 1;
                        }
                        if (i7 < 0) {
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        iArr = Arrays.copyOf(iArr, i7);
                    }
                    int[] iArr2 = iArr;
                    iArr[i5] = i4;
                    i4++;
                    i5 = i6;
                    iArr = iArr2;
                }
                xt5Var = i5 == 0 ? xt5.c : new xt5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    xt5Var = xwc.a;
                } else if (i3 == 5) {
                    xt5Var = xwc.b;
                } else if (i3 == 6) {
                    xt5Var = xwc.c;
                } else if (i3 == 7) {
                    xt5Var = xwc.d;
                } else if (i3 != 8) {
                    xt5 xt5Var2 = xwc.a;
                } else {
                    xt5Var = xwc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            f50 f50Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    ki9 ki9Var = this.d;
                    ki9Var.getClass();
                    if (ki9Var.a != 0) {
                        ki9 ki9Var2 = this.d;
                        ki9Var2.getClass();
                        byte b = ki9Var2.a;
                        qc3 qc3Var = (qc3) f50Var;
                        g5f.p(i8 >= 29);
                        qc3Var.i = b;
                    }
                }
                qc3 qc3Var2 = (qc3) f50Var;
                g5f.p(i8 >= 29);
                qc3Var2.i = (byte) 0;
            }
            mga mgaVar = new mga(sr4Var);
            mgaVar.c = xt5Var;
            mgaVar.d = this.G;
            mgaVar.e = this.H;
            ((qc3) f50Var).c(mgaVar.g());
            G0(this.d0);
        } catch (a50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // ls6
    public final void m0(long j) {
        ((qc3) this.c1).J = j;
    }

    @Override // ei0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        qc3 qc3Var = (qc3) this.c1;
        if (qc3Var.p()) {
            return qc3Var.O && !qc3Var.n();
        }
        return true;
    }

    @Override // ei0
    public final boolean o() {
        if (((qc3) this.c1).n()) {
            this.s1 = -9223372036854775807L;
            this.t1 = true;
            return true;
        }
        if (!this.t1 || !this.q1 || !p() || m()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.s1;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.s1 = elapsedRealtime;
        return true;
    }

    @Override // ls6
    public final void o0() {
        ((qc3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.s(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // ls6, ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        jj2 jj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((qc3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        wb3 wb3Var = new wb3();
        this.O0 = wb3Var;
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new s40(jj2Var, wb3Var, b));
        }
        ki9 ki9Var = this.d;
        ki9Var.getClass();
        boolean z3 = ki9Var.b;
        f50 f50Var = this.c1;
        if (z3) {
            qc3 qc3Var = (qc3) f50Var;
            g5f.p(qc3Var.S);
            if (!qc3Var.Y) {
                qc3Var.Y = true;
                qc3Var.v();
            }
        } else {
            qc3 qc3Var2 = (qc3) f50Var;
            if (qc3Var2.Y) {
                qc3Var2.Y = false;
                qc3Var2.v();
            }
        }
        zn8 zn8Var = this.f;
        zn8Var.getClass();
        qc3 qc3Var3 = (qc3) f50Var;
        qc3Var3.m = zn8Var;
        epb epbVar = this.h;
        epbVar.getClass();
        ((u50) qc3Var3.r).f = epbVar;
        qc3Var3.n = new fj4((Object) this, (byte) 17);
    }

    @Override // ls6
    public final boolean r0(long j, long j2, es6 es6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, sr4 sr4Var) {
        fs6 fs6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            es6Var.getClass();
            es6Var.d(i);
            return true;
        }
        if (z) {
            if (es6Var != null) {
                es6Var.d(i);
            }
            this.O0.f += i3;
            ((qc3) this.c1).G = true;
            return true;
        }
        try {
            try {
                fs6Var = this;
                try {
                    zf zfVar = new zf(fs6Var, byteBuffer, j3, i3);
                    if (es6Var != null) {
                        es6Var.i(zfVar);
                    } else {
                        zfVar.run();
                    }
                    if (!fs6Var.e1.get()) {
                        fs6Var.r1 = j3;
                        return false;
                    }
                    if (es6Var != null) {
                        es6Var.d(i);
                    }
                    fs6Var.O0.e += i3;
                    return true;
                } catch (b50 e) {
                    e = e;
                    b50 b50Var = e;
                    sr4 sr4Var2 = fs6Var.i1;
                    if (fs6Var.x0) {
                        ki9 ki9Var = fs6Var.d;
                        ki9Var.getClass();
                        if (ki9Var.a != 0) {
                            i5 = 5004;
                            throw fs6Var.e(b50Var, sr4Var2, b50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw fs6Var.e(b50Var, sr4Var2, b50Var.a, i5);
                } catch (e50 e2) {
                    e = e2;
                    e50 e50Var = e;
                    if (fs6Var.x0) {
                        ki9 ki9Var2 = fs6Var.d;
                        ki9Var2.getClass();
                        if (ki9Var2.a != 0) {
                            i4 = 5003;
                            throw fs6Var.e(e50Var, sr4Var, e50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw fs6Var.e(e50Var, sr4Var, e50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                sma.l(e4);
                return false;
            }
        } catch (b50 e5) {
            e = e5;
            fs6Var = this;
        } catch (e50 e6) {
            e = e6;
            fs6Var = this;
        }
    }

    @Override // ls6, ei0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((qc3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // ei0
    public final void t() {
        bo6 bo6Var;
        ((u50) ((qc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (bo6Var = this.d1) == null) {
            return;
        }
        bo6Var.b();
    }

    @Override // ls6
    public final void u0() {
        try {
            ((qc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (e50 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // ei0
    public final void v() {
        f50 f50Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                ku2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((qc3) f50Var).w();
            }
        }
    }

    @Override // ei0
    public final void w() {
        ((qc3) this.c1).r();
        this.q1 = true;
    }

    @Override // ei0
    public final void x() {
        M0();
        this.q1 = false;
        ((qc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // ei0
    public final cs6 h() {
        return this;
    }
}
