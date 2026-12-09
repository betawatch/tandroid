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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class gs6 extends ms6 implements ds6 {
    public final Context a1;
    public final jj2 b1;
    public final f50 c1;
    public final co6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public ur4 i1;
    public ur4 j1;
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
    public gs6(Context context, es6 es6Var, Handler handler, w84 w84Var, f50 f50Var) {
        super(context.getApplicationContext(), 1, es6Var);
        co6 co6Var = Build.VERSION.SDK_INT >= 35 ? new co6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = f50Var;
        this.d1 = co6Var;
        this.p1 = -1000;
        this.b1 = new jj2(handler, w84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static mh9 L0(ur4 ur4Var, boolean z, f50 f50Var) {
        if (ur4Var.t == null) {
            au5 au5Var = cu5.b;
            return mh9.e;
        }
        if (((sc3) f50Var).j(ur4Var) != 0) {
            List e = ss6.e("audio/raw", false, false);
            js6 js6Var = e.isEmpty() ? null : (js6) e.get(0);
            if (js6Var != null) {
                return cu5.u(js6Var);
            }
        }
        return ss6.g(ur4Var, z, false);
    }

    @Override // ms6
    public final boolean E0(ur4 ur4Var) {
        ti9 ti9Var = this.d;
        ti9Var.getClass();
        if (ti9Var.a != 0) {
            int J0 = J0(ur4Var);
            if ((J0 & 512) != 0) {
                ti9 ti9Var2 = this.d;
                ti9Var2.getClass();
                if (ti9Var2.a == 2 || (J0 & 1024) != 0 || (ur4Var.R == 0 && ur4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((sc3) this.c1).j(ur4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (js6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // ms6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(ur4 ur4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = j07.a(1, 0, 0, 0);
        if (!gm7.i(ur4Var.t)) {
            return j07.a(0, 0, 0, 0);
        }
        int i2 = ur4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        f50 f50Var = this.c1;
        if (z4) {
            if (z3) {
                List e = ss6.e("audio/raw", false, false);
            }
            i = J0(ur4Var);
            if (((sc3) f50Var).j(ur4Var) != 0) {
                return j07.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(ur4Var.t) || ((sc3) f50Var).j(ur4Var) != 0) {
                if (((sc3) f50Var).j(wkc.G(2, ur4Var.N, ur4Var.P)) != 0) {
                    mh9 L0 = L0(ur4Var, false, f50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return j07.a(2, 0, 0, 0);
                        }
                        js6 js6Var = (js6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = js6Var.e(context, ur4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                js6 js6Var2 = (js6) L0.get(i4);
                                if (js6Var2.e(context, ur4Var)) {
                                    z = false;
                                    js6Var = js6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && js6Var.f(ur4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (js6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(ur4Var.t)) {
        }
        if (((sc3) f50Var).j(wkc.G(2, ur4Var.N, ur4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(ur4 ur4Var) {
        t10 a;
        sc3 sc3Var = (sc3) this.c1;
        if (sc3Var.a0) {
            a = t10.d;
        } else {
            x10 b = ((u50) sc3Var.r).b(sc3Var.i(ur4Var));
            s10 s10Var = new s10();
            s10Var.a = b.a;
            s10Var.b = b.b;
            s10Var.c = b.c;
            a = s10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(js6 js6Var, ur4 ur4Var) {
        if ("OMX.google.raw.decoder".equals(js6Var.a) && Build.VERSION.SDK_INT == 23 && !wkc.Q(this.a1)) {
            return -1;
        }
        return ur4Var.u;
    }

    @Override // ms6
    public fc3 M(js6 js6Var, ur4 ur4Var, ur4 ur4Var2, boolean z) {
        fc3 b = js6Var.b(ur4Var, ur4Var2);
        int i = b.e;
        if (this.X == null && E0(ur4Var2)) {
            i |= 32768;
        }
        if (K0(js6Var, ur4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new fc3(js6Var.a, ur4Var, ur4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((sc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // ms6
    public final ArrayList W(ur4 ur4Var, boolean z) {
        mh9 L0 = L0(ur4Var, z, this.c1);
        HashMap hashMap = ss6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new s01(new ns6(this.a1, ur4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // ms6
    public final long X(long j, long j2, boolean z) {
        sc3 sc3Var = (sc3) this.c1;
        boolean z2 = sc3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = sc3Var.g();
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
    @Override // ms6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dq Z(js6 js6Var, ur4 ur4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        ur4[] ur4VarArr = this.s;
        ur4VarArr.getClass();
        int K0 = K0(js6Var, ur4Var);
        String str2 = js6Var.a;
        int i2 = 0;
        if (ur4VarArr.length != 1) {
            for (ur4 ur4Var2 : ur4VarArr) {
                if (js6Var.b(ur4Var, ur4Var2).d != 0) {
                    K0 = Math.max(K0, K0(js6Var, ur4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = zy6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = js6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = ur4Var.N;
                str = ur4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = ur4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                w2f.b(mediaFormat, ur4Var.w);
                w2f.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = rm2.b(ur4Var);
                    if (b != null) {
                        w2f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        w2f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                f50 f50Var = this.c1;
                if (i3 >= 24) {
                    if (((sc3) f50Var).j(wkc.G(4, ur4Var.N, i6)) == 2) {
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
                    b20 b20Var = ((sc3) f50Var).r;
                    b10 b10Var = b20Var instanceof u50 ? ((u50) b20Var).g : null;
                    int i7 = 12;
                    if (b10Var == null) {
                        ood.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        ou5 ou5Var = ar5.a;
                        cu5 cu5Var = b10Var.d;
                        int size = cu5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = cu5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (ar5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            cu5 cu5Var2 = b10Var.c;
                            int size2 = cu5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = cu5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (ar5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(js6Var.b) || "audio/raw".equals(str)) ? null : ur4Var;
                return new dq(js6Var, mediaFormat, ur4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = js6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = ur4Var.N;
        str = ur4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = ur4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        w2f.b(mediaFormat2, ur4Var.w);
        w2f.a(mediaFormat2, "max-input-size", i42);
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
        this.j1 = ("audio/raw".equals(js6Var.b) || "audio/raw".equals(str)) ? null : ur4Var;
        return new dq(js6Var, mediaFormat2, ur4Var, null, mediaCrypto, this.d1);
    }

    @Override // ms6
    public final void a0(bc3 bc3Var) {
        ur4 ur4Var;
        mj2 mj2Var;
        if (Build.VERSION.SDK_INT < 29 || (ur4Var = bc3Var.a) == null || !Objects.equals(ur4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = bc3Var.f;
        byteBuffer.getClass();
        ur4 ur4Var2 = bc3Var.a;
        ur4Var2.getClass();
        int i = ur4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            sc3 sc3Var = (sc3) this.c1;
            s50 s50Var = sc3Var.t;
            if (s50Var == null || !s50Var.c() || (mj2Var = sc3Var.p) == null || !((a20) mj2Var.e).k) {
                return;
            }
            sc3Var.t.d(i, i2);
        }
    }

    @Override // ds6
    public final void c(pn8 pn8Var) {
        ((sc3) this.c1).C(pn8Var);
    }

    @Override // ms6, di0, mo8
    public final void d(int i, Object obj) {
        co6 co6Var;
        f50 f50Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            sc3 sc3Var = (sc3) f50Var;
            if (sc3Var.K != floatValue) {
                sc3Var.K = floatValue;
                if (sc3Var.p()) {
                    sc3Var.t.a.setVolume(sc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            y00 y00Var = (y00) obj;
            y00Var.getClass();
            sc3 sc3Var2 = (sc3) f50Var;
            if (sc3Var2.u.equals(y00Var)) {
                return;
            }
            sc3Var2.u = y00Var;
            if (sc3Var2.Y) {
                return;
            }
            sc3Var2.v();
            return;
        }
        if (i == 6) {
            dc0 dc0Var = (dc0) obj;
            dc0Var.getClass();
            ((sc3) f50Var).A(dc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            sc3 sc3Var3 = (sc3) f50Var;
            sc3Var3.W = audioDeviceInfo;
            s50 s50Var = sc3Var3.t;
            if (s50Var != null) {
                s50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            fs6 fs6Var = this.c0;
            if (fs6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            fs6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            sc3 sc3Var4 = (sc3) f50Var;
            sc3Var4.y = ((Boolean) obj).booleanValue();
            rc3 rc3Var = new rc3(sc3Var4.E() ? pn8.d : sc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (sc3Var4.p()) {
                sc3Var4.v = rc3Var;
                return;
            } else {
                sc3Var4.w = rc3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((sc3) f50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (co6Var = this.d1) == null) {
                return;
            }
            co6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((sc3) f50Var).y((b20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        sc3 sc3Var5 = (sc3) f50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (sc3Var5.X != intValue2) {
            sc3Var5.X = intValue2;
            sc3Var5.v();
        }
    }

    @Override // ms6
    public final void g0(Exception exc) {
        ood.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new r40(jj2Var, exc, (byte) 0));
        }
    }

    @Override // ms6
    public final void h0(long j, long j2, String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new v40((Object) jj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // di0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // ms6
    public final void i0(pm2 pm2Var) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new f40(jj2Var, pm2Var, (byte) 3));
        }
    }

    @Override // ds6
    public final pn8 j() {
        return ((sc3) this.c1).x;
    }

    @Override // ms6
    public final void j0(String str) {
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new f40(jj2Var, str, (byte) 2));
        }
    }

    @Override // ds6
    public final long k() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // ms6
    public final fc3 k0(dq4 dq4Var) {
        ur4 ur4Var = (ur4) dq4Var.c;
        ur4Var.getClass();
        this.i1 = ur4Var;
        fc3 k0 = super.k0(dq4Var);
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        if (handler != null) {
            handler.post(new wx6((Object) jj2Var, (Object) ur4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // ds6
    public final boolean l() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // ms6
    public final void l0(ur4 ur4Var, MediaFormat mediaFormat) {
        int integer;
        ur4 ur4Var2 = this.j1;
        yt5 yt5Var = null;
        if (ur4Var2 != null) {
            ur4Var = ur4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = ur4Var.t;
            int i = ur4Var.N;
            int F = "audio/raw".equals(str) ? ur4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? wkc.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = ur4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            tr4 tr4Var = new tr4();
            tr4Var.s = gm7.n("audio/raw");
            tr4Var.P = F;
            tr4Var.Q = ur4Var.R;
            tr4Var.R = ur4Var.S;
            tr4Var.l = ur4Var.m;
            tr4Var.a = ur4Var.a;
            tr4Var.b = ur4Var.b;
            tr4Var.c = cu5.q(ur4Var.c);
            tr4Var.d = ur4Var.d;
            tr4Var.e = ur4Var.e;
            tr4Var.f = ur4Var.f;
            tr4Var.M = integer2;
            tr4Var.N = i2;
            tr4Var.O = mediaFormat.getInteger("sample-rate");
            ur4Var = new ur4(tr4Var);
            boolean z = this.g1;
            int i3 = ur4Var.N;
            if (z && i3 == 6 && i < 6) {
                p5f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            w47.b("cannot store more than MAX_VALUE elements");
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
                yt5Var = i5 == 0 ? yt5.c : new yt5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    yt5Var = gxc.a;
                } else if (i3 == 5) {
                    yt5Var = gxc.b;
                } else if (i3 == 6) {
                    yt5Var = gxc.c;
                } else if (i3 == 7) {
                    yt5Var = gxc.d;
                } else if (i3 != 8) {
                    yt5 yt5Var2 = gxc.a;
                } else {
                    yt5Var = gxc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            f50 f50Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    ti9 ti9Var = this.d;
                    ti9Var.getClass();
                    if (ti9Var.a != 0) {
                        ti9 ti9Var2 = this.d;
                        ti9Var2.getClass();
                        byte b = ti9Var2.a;
                        sc3 sc3Var = (sc3) f50Var;
                        p5f.p(i8 >= 29);
                        sc3Var.i = b;
                    }
                }
                sc3 sc3Var2 = (sc3) f50Var;
                p5f.p(i8 >= 29);
                sc3Var2.i = (byte) 0;
            }
            uga ugaVar = new uga(ur4Var);
            ugaVar.c = yt5Var;
            ugaVar.d = this.G;
            ugaVar.e = this.H;
            ((sc3) f50Var).c(ugaVar.g());
            G0(this.d0);
        } catch (a50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // ms6
    public final void m0(long j) {
        ((sc3) this.c1).J = j;
    }

    @Override // di0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        sc3 sc3Var = (sc3) this.c1;
        if (sc3Var.p()) {
            return sc3Var.O && !sc3Var.n();
        }
        return true;
    }

    @Override // di0
    public final boolean o() {
        if (((sc3) this.c1).n()) {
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

    @Override // ms6
    public final void o0() {
        ((sc3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.h(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // ms6, di0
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
            ((sc3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // di0
    public final void r(boolean z, boolean z2) {
        yb3 yb3Var = new yb3();
        this.O0 = yb3Var;
        jj2 jj2Var = this.b1;
        Handler handler = (Handler) jj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new s40(jj2Var, yb3Var, b));
        }
        ti9 ti9Var = this.d;
        ti9Var.getClass();
        boolean z3 = ti9Var.b;
        f50 f50Var = this.c1;
        if (z3) {
            sc3 sc3Var = (sc3) f50Var;
            p5f.p(sc3Var.S);
            if (!sc3Var.Y) {
                sc3Var.Y = true;
                sc3Var.v();
            }
        } else {
            sc3 sc3Var2 = (sc3) f50Var;
            if (sc3Var2.Y) {
                sc3Var2.Y = false;
                sc3Var2.v();
            }
        }
        jo8 jo8Var = this.f;
        jo8Var.getClass();
        sc3 sc3Var3 = (sc3) f50Var;
        sc3Var3.m = jo8Var;
        ipb ipbVar = this.h;
        ipbVar.getClass();
        ((u50) sc3Var3.r).f = ipbVar;
        sc3Var3.n = new so4((Object) this, (byte) 15);
    }

    @Override // ms6
    public final boolean r0(long j, long j2, fs6 fs6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ur4 ur4Var) {
        gs6 gs6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            fs6Var.getClass();
            fs6Var.d(i);
            return true;
        }
        if (z) {
            if (fs6Var != null) {
                fs6Var.d(i);
            }
            this.O0.f += i3;
            ((sc3) this.c1).G = true;
            return true;
        }
        try {
            try {
                gs6Var = this;
                try {
                    ag agVar = new ag(gs6Var, byteBuffer, j3, i3);
                    if (fs6Var != null) {
                        fs6Var.i(agVar);
                    } else {
                        agVar.run();
                    }
                    if (!gs6Var.e1.get()) {
                        gs6Var.r1 = j3;
                        return false;
                    }
                    if (fs6Var != null) {
                        fs6Var.d(i);
                    }
                    gs6Var.O0.e += i3;
                    return true;
                } catch (b50 e) {
                    e = e;
                    b50 b50Var = e;
                    ur4 ur4Var2 = gs6Var.i1;
                    if (gs6Var.x0) {
                        ti9 ti9Var = gs6Var.d;
                        ti9Var.getClass();
                        if (ti9Var.a != 0) {
                            i5 = 5004;
                            throw gs6Var.e(b50Var, ur4Var2, b50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw gs6Var.e(b50Var, ur4Var2, b50Var.a, i5);
                } catch (e50 e2) {
                    e = e2;
                    e50 e50Var = e;
                    if (gs6Var.x0) {
                        ti9 ti9Var2 = gs6Var.d;
                        ti9Var2.getClass();
                        if (ti9Var2.a != 0) {
                            i4 = 5003;
                            throw gs6Var.e(e50Var, ur4Var, e50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw gs6Var.e(e50Var, ur4Var, e50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                zma.k(e4);
                return false;
            }
        } catch (b50 e5) {
            e = e5;
            gs6Var = this;
        } catch (e50 e6) {
            e = e6;
            gs6Var = this;
        }
    }

    @Override // ms6, di0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((sc3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // di0
    public final void t() {
        co6 co6Var;
        ((u50) ((sc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (co6Var = this.d1) == null) {
            return;
        }
        co6Var.b();
    }

    @Override // ms6
    public final void u0() {
        try {
            ((sc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (e50 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // di0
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
                lu2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((sc3) f50Var).w();
            }
        }
    }

    @Override // di0
    public final void w() {
        ((sc3) this.c1).r();
        this.q1 = true;
    }

    @Override // di0
    public final void x() {
        M0();
        this.q1 = false;
        ((sc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // di0
    public final ds6 h() {
        return this;
    }
}
