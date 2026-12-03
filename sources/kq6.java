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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class kq6 extends qq6 implements hq6 {
    public final Context a1;
    public final bj2 b1;
    public final v40 c1;
    public final hm6 d1;
    public final AtomicBoolean e1;
    public int f1;
    public boolean g1;
    public boolean h1;
    public er4 i1;
    public er4 j1;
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
    public kq6(Context context, iq6 iq6Var, Handler handler, p84 p84Var, v40 v40Var) {
        super(context.getApplicationContext(), 1, iq6Var);
        hm6 hm6Var = Build.VERSION.SDK_INT >= 35 ? new hm6() : null;
        this.a1 = context.getApplicationContext();
        this.c1 = v40Var;
        this.d1 = hm6Var;
        this.p1 = -1000;
        this.b1 = new bj2(handler, p84Var);
        this.e1 = new AtomicBoolean();
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    public static te9 L0(er4 er4Var, boolean z, v40 v40Var) {
        if (er4Var.t == null) {
            is5 is5Var = ks5.b;
            return te9.e;
        }
        if (((jc3) v40Var).j(er4Var) != 0) {
            List e = wq6.e("audio/raw", false, false);
            nq6 nq6Var = e.isEmpty() ? null : (nq6) e.get(0);
            if (nq6Var != null) {
                return ks5.u(nq6Var);
            }
        }
        return wq6.g(er4Var, z, false);
    }

    @Override // qq6
    public final boolean E0(er4 er4Var) {
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        if (ag9Var.a != 0) {
            int J0 = J0(er4Var);
            if ((J0 & 512) != 0) {
                ag9 ag9Var2 = this.d;
                ag9Var2.getClass();
                if (ag9Var2.a == 2 || (J0 & 1024) != 0 || (er4Var.R == 0 && er4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((jc3) this.c1).j(er4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (nq6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // qq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(er4 er4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = x07.a(1, 0, 0, 0);
        if (!jk7.i(er4Var.t)) {
            return x07.a(0, 0, 0, 0);
        }
        int i2 = er4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        v40 v40Var = this.c1;
        if (z4) {
            if (z3) {
                List e = wq6.e("audio/raw", false, false);
            }
            i = J0(er4Var);
            if (((jc3) v40Var).j(er4Var) != 0) {
                return x07.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(er4Var.t) || ((jc3) v40Var).j(er4Var) != 0) {
                if (((jc3) v40Var).j(hic.G(2, er4Var.N, er4Var.P)) != 0) {
                    te9 L0 = L0(er4Var, false, v40Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return x07.a(2, 0, 0, 0);
                        }
                        nq6 nq6Var = (nq6) L0.get(0);
                        Context context = this.a1;
                        boolean e2 = nq6Var.e(context, er4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                nq6 nq6Var2 = (nq6) L0.get(i4);
                                if (nq6Var2.e(context, er4Var)) {
                                    z = false;
                                    nq6Var = nq6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && nq6Var.f(er4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (nq6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(er4Var.t)) {
        }
        if (((jc3) v40Var).j(hic.G(2, er4Var.N, er4Var.P)) != 0) {
        }
        return a;
    }

    public final int J0(er4 er4Var) {
        j10 a;
        jc3 jc3Var = (jc3) this.c1;
        if (jc3Var.a0) {
            a = j10.d;
        } else {
            n10 b = ((k50) jc3Var.r).b(jc3Var.i(er4Var));
            i10 i10Var = new i10();
            i10Var.a = b.a;
            i10Var.b = b.b;
            i10Var.c = b.c;
            a = i10Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(nq6 nq6Var, er4 er4Var) {
        if ("OMX.google.raw.decoder".equals(nq6Var.a) && Build.VERSION.SDK_INT == 23 && !hic.Q(this.a1)) {
            return -1;
        }
        return er4Var.u;
    }

    @Override // qq6
    public wb3 M(nq6 nq6Var, er4 er4Var, er4 er4Var2, boolean z) {
        wb3 b = nq6Var.b(er4Var, er4Var2);
        int i = b.e;
        if (this.X == null && E0(er4Var2)) {
            i |= 32768;
        }
        if (K0(nq6Var, er4Var2) > this.f1) {
            i |= 64;
        }
        int i2 = i;
        return new wb3(nq6Var.a, er4Var, er4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        n();
        long h = ((jc3) this.c1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.l1) {
                h = Math.max(this.k1, h);
            }
            this.k1 = h;
            this.l1 = false;
        }
    }

    @Override // qq6
    public final ArrayList W(er4 er4Var, boolean z) {
        te9 L0 = L0(er4Var, z, this.c1);
        HashMap hashMap = wq6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i01(new rq6(this.a1, er4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // qq6
    public final long X(long j, long j2, boolean z) {
        jc3 jc3Var = (jc3) this.c1;
        boolean z2 = jc3Var.n() && this.r1 != -9223372036854775807L;
        if (this.q1) {
            long g = jc3Var.g();
            if (this.o1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.r1 - j) / (i() != null ? i().a : 1.0f)) / 2.0f));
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
    @Override // qq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rp Z(nq6 nq6Var, er4 er4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        er4[] er4VarArr = this.s;
        er4VarArr.getClass();
        int K0 = K0(nq6Var, er4Var);
        String str2 = nq6Var.a;
        int i2 = 0;
        if (er4VarArr.length != 1) {
            for (er4 er4Var2 : er4VarArr) {
                if (nq6Var.b(er4Var, er4Var2).d != 0) {
                    K0 = Math.max(K0, K0(nq6Var, er4Var2));
                }
            }
        }
        this.f1 = K0;
        HashSet hashSet = ex6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.g1 = z;
                this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = nq6Var.c;
                int i4 = this.f1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = er4Var.N;
                str = er4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = er4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                e0f.b(mediaFormat, er4Var.w);
                e0f.a(mediaFormat, "max-input-size", i4);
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
                    Pair b = jm2.b(er4Var);
                    if (b != null) {
                        e0f.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                        e0f.a(mediaFormat, "level", ((Integer) b.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                v40 v40Var = this.c1;
                if (i3 >= 24) {
                    if (((jc3) v40Var).j(hic.G(4, er4Var.N, i6)) == 2) {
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
                    r10 r10Var = ((jc3) v40Var).r;
                    r00 r00Var = r10Var instanceof k50 ? ((k50) r10Var).g : null;
                    int i7 = 12;
                    if (r00Var == null) {
                        amd.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        ws5 ws5Var = ip5.a;
                        ks5 ks5Var = r00Var.d;
                        int size = ks5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = ks5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (ip5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            ks5 ks5Var2 = r00Var.c;
                            int size2 = ks5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = ks5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (ip5.a.contains(num2)) {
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
                this.j1 = ("audio/raw".equals(nq6Var.b) || "audio/raw".equals(str)) ? null : er4Var;
                return new rp(nq6Var, mediaFormat, er4Var, null, mediaCrypto, this.d1);
            }
        }
        z = false;
        this.g1 = z;
        this.h1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = nq6Var.c;
        int i42 = this.f1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = er4Var.N;
        str = er4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = er4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        e0f.b(mediaFormat2, er4Var.w);
        e0f.a(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        v40 v40Var2 = this.c1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.j1 = ("audio/raw".equals(nq6Var.b) || "audio/raw".equals(str)) ? null : er4Var;
        return new rp(nq6Var, mediaFormat2, er4Var, null, mediaCrypto, this.d1);
    }

    @Override // qq6
    public final void a0(sb3 sb3Var) {
        er4 er4Var;
        ej2 ej2Var;
        if (Build.VERSION.SDK_INT < 29 || (er4Var = sb3Var.a) == null || !Objects.equals(er4Var.t, "audio/opus") || !this.x0) {
            return;
        }
        ByteBuffer byteBuffer = sb3Var.f;
        byteBuffer.getClass();
        er4 er4Var2 = sb3Var.a;
        er4Var2.getClass();
        int i = er4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            jc3 jc3Var = (jc3) this.c1;
            i50 i50Var = jc3Var.t;
            if (i50Var == null || !i50Var.c() || (ej2Var = jc3Var.p) == null || !((q10) ej2Var.e).k) {
                return;
            }
            jc3Var.t.d(i, i2);
        }
    }

    @Override // hq6
    public final void c(uk8 uk8Var) {
        ((jc3) this.c1).C(uk8Var);
    }

    @Override // qq6, th0, rl8
    public final void d(int i, Object obj) {
        hm6 hm6Var;
        v40 v40Var = this.c1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            jc3 jc3Var = (jc3) v40Var;
            if (jc3Var.K != floatValue) {
                jc3Var.K = floatValue;
                if (jc3Var.p()) {
                    jc3Var.t.a.setVolume(jc3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            o00 o00Var = (o00) obj;
            o00Var.getClass();
            jc3 jc3Var2 = (jc3) v40Var;
            if (jc3Var2.u.equals(o00Var)) {
                return;
            }
            jc3Var2.u = o00Var;
            if (jc3Var2.Y) {
                return;
            }
            jc3Var2.v();
            return;
        }
        if (i == 6) {
            tb0 tb0Var = (tb0) obj;
            tb0Var.getClass();
            ((jc3) v40Var).A(tb0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            jc3 jc3Var3 = (jc3) v40Var;
            jc3Var3.W = audioDeviceInfo;
            i50 i50Var = jc3Var3.t;
            if (i50Var != null) {
                i50Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.p1 = ((Integer) obj).intValue();
            jq6 jq6Var = this.c0;
            if (jq6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.p1));
            jq6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            jc3 jc3Var4 = (jc3) v40Var;
            jc3Var4.y = ((Boolean) obj).booleanValue();
            ic3 ic3Var = new ic3(jc3Var4.E() ? uk8.d : jc3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (jc3Var4.p()) {
                jc3Var4.v = ic3Var;
                return;
            } else {
                jc3Var4.w = ic3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((jc3) v40Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (hm6Var = this.d1) == null) {
                return;
            }
            hm6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((jc3) v40Var).y((r10) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        jc3 jc3Var5 = (jc3) v40Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (jc3Var5.X != intValue2) {
            jc3Var5.X = intValue2;
            jc3Var5.v();
        }
    }

    @Override // qq6
    public final void g0(Exception exc) {
        amd.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new h40(bj2Var, exc, (byte) 0));
        }
    }

    @Override // qq6
    public final void h0(long j, long j2, String str) {
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new l40((Object) bj2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // hq6
    public final uk8 i() {
        return ((jc3) this.c1).x;
    }

    @Override // qq6
    public final void i0(hm2 hm2Var) {
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new x30(bj2Var, hm2Var, (byte) 2));
        }
    }

    @Override // hq6
    public final long j() {
        if (this.n == 2) {
            M0();
        }
        return this.k1;
    }

    @Override // qq6
    public final void j0(String str) {
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new x30(bj2Var, str, (byte) 1));
        }
    }

    @Override // hq6
    public final boolean k() {
        boolean z = this.n1;
        this.n1 = false;
        return z;
    }

    @Override // qq6
    public final wb3 k0(em4 em4Var) {
        er4 er4Var = (er4) em4Var.c;
        er4Var.getClass();
        this.i1 = er4Var;
        wb3 k0 = super.k0(em4Var);
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        if (handler != null) {
            handler.post(new bw6((Object) bj2Var, (Object) er4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // th0
    public final String l() {
        return "MediaCodecAudioRenderer";
    }

    @Override // qq6
    public final void l0(er4 er4Var, MediaFormat mediaFormat) {
        int integer;
        er4 er4Var2 = this.j1;
        gs5 gs5Var = null;
        if (er4Var2 != null) {
            er4Var = er4Var2;
        } else if (this.c0 != null) {
            mediaFormat.getClass();
            String str = er4Var.t;
            int i = er4Var.N;
            int F = "audio/raw".equals(str) ? er4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? hic.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = er4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            dr4 dr4Var = new dr4();
            dr4Var.s = jk7.n("audio/raw");
            dr4Var.P = F;
            dr4Var.Q = er4Var.R;
            dr4Var.R = er4Var.S;
            dr4Var.l = er4Var.m;
            dr4Var.a = er4Var.a;
            dr4Var.b = er4Var.b;
            dr4Var.c = ks5.q(er4Var.c);
            dr4Var.d = er4Var.d;
            dr4Var.e = er4Var.e;
            dr4Var.f = er4Var.f;
            dr4Var.M = integer2;
            dr4Var.N = i2;
            dr4Var.O = mediaFormat.getInteger("sample-rate");
            er4Var = new er4(dr4Var);
            boolean z = this.g1;
            int i3 = er4Var.N;
            if (z && i3 == 6 && i < 6) {
                v2f.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            c37.c("cannot store more than MAX_VALUE elements");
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
                gs5Var = i5 == 0 ? gs5.c : new gs5(iArr, i5);
            } else if (this.h1) {
                if (i3 == 3) {
                    gs5Var = quc.a;
                } else if (i3 == 5) {
                    gs5Var = quc.b;
                } else if (i3 == 6) {
                    gs5Var = quc.c;
                } else if (i3 == 7) {
                    gs5Var = quc.d;
                } else if (i3 != 8) {
                    gs5 gs5Var2 = quc.a;
                } else {
                    gs5Var = quc.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            v40 v40Var = this.c1;
            if (i8 >= 29) {
                if (this.x0) {
                    ag9 ag9Var = this.d;
                    ag9Var.getClass();
                    if (ag9Var.a != 0) {
                        ag9 ag9Var2 = this.d;
                        ag9Var2.getClass();
                        byte b = ag9Var2.a;
                        jc3 jc3Var = (jc3) v40Var;
                        v2f.p(i8 >= 29);
                        jc3Var.i = b;
                    }
                }
                jc3 jc3Var2 = (jc3) v40Var;
                v2f.p(i8 >= 29);
                jc3Var2.i = (byte) 0;
            }
            hea heaVar = new hea(er4Var);
            heaVar.b = gs5Var;
            heaVar.c = this.G;
            heaVar.d = this.H;
            ((jc3) v40Var).c(heaVar.h());
            G0(this.d0);
        } catch (q40 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // qq6
    public final void m0(long j) {
        ((jc3) this.c1).J = j;
    }

    @Override // th0
    public final boolean n() {
        if (!this.K0) {
            return false;
        }
        jc3 jc3Var = (jc3) this.c1;
        if (jc3Var.p()) {
            return jc3Var.O && !jc3Var.n();
        }
        return true;
    }

    @Override // th0
    public final boolean o() {
        if (((jc3) this.c1).n()) {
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

    @Override // qq6
    public final void o0() {
        ((jc3) this.c1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.t(r3.O0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // qq6, th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        bj2 bj2Var = this.b1;
        this.m1 = true;
        this.i1 = null;
        this.r1 = -9223372036854775807L;
        this.o1 = false;
        try {
            ((jc3) this.c1).f();
        } finally {
            super.q();
        }
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        pb3 pb3Var = new pb3();
        this.O0 = pb3Var;
        bj2 bj2Var = this.b1;
        Handler handler = (Handler) bj2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new i40(bj2Var, pb3Var, b));
        }
        ag9 ag9Var = this.d;
        ag9Var.getClass();
        boolean z3 = ag9Var.b;
        v40 v40Var = this.c1;
        if (z3) {
            jc3 jc3Var = (jc3) v40Var;
            v2f.p(jc3Var.S);
            if (!jc3Var.Y) {
                jc3Var.Y = true;
                jc3Var.v();
            }
        } else {
            jc3 jc3Var2 = (jc3) v40Var;
            if (jc3Var2.Y) {
                jc3Var2.Y = false;
                jc3Var2.v();
            }
        }
        ol8 ol8Var = this.f;
        ol8Var.getClass();
        jc3 jc3Var3 = (jc3) v40Var;
        jc3Var3.m = ol8Var;
        rmb rmbVar = this.h;
        rmbVar.getClass();
        ((k50) jc3Var3.r).f = rmbVar;
        jc3Var3.n = new gj4((Object) this, (byte) 15);
    }

    @Override // qq6
    public final boolean r0(long j, long j2, jq6 jq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, er4 er4Var) {
        kq6 kq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.r1 = -9223372036854775807L;
        if (this.j1 != null && (i2 & 2) != 0) {
            jq6Var.getClass();
            jq6Var.c(i);
            return true;
        }
        if (z) {
            if (jq6Var != null) {
                jq6Var.c(i);
            }
            this.O0.f += i3;
            ((jc3) this.c1).G = true;
            return true;
        }
        try {
            try {
                kq6Var = this;
                try {
                    of ofVar = new of(kq6Var, byteBuffer, j3, i3);
                    if (jq6Var != null) {
                        jq6Var.h(ofVar);
                    } else {
                        ofVar.run();
                    }
                    if (!kq6Var.e1.get()) {
                        kq6Var.r1 = j3;
                        return false;
                    }
                    if (jq6Var != null) {
                        jq6Var.c(i);
                    }
                    kq6Var.O0.e += i3;
                    return true;
                } catch (r40 e) {
                    e = e;
                    r40 r40Var = e;
                    er4 er4Var2 = kq6Var.i1;
                    if (kq6Var.x0) {
                        ag9 ag9Var = kq6Var.d;
                        ag9Var.getClass();
                        if (ag9Var.a != 0) {
                            i5 = 5004;
                            throw kq6Var.e(r40Var, er4Var2, r40Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw kq6Var.e(r40Var, er4Var2, r40Var.a, i5);
                } catch (u40 e2) {
                    e = e2;
                    u40 u40Var = e;
                    if (kq6Var.x0) {
                        ag9 ag9Var2 = kq6Var.d;
                        ag9Var2.getClass();
                        if (ag9Var2.a != 0) {
                            i4 = 5003;
                            throw kq6Var.e(u40Var, er4Var, u40Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw kq6Var.e(u40Var, er4Var, u40Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                cqa.k(e4);
                return false;
            }
        } catch (r40 e5) {
            e = e5;
            kq6Var = this;
        } catch (u40 e6) {
            e = e6;
            kq6Var = this;
        }
    }

    @Override // qq6, th0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((jc3) this.c1).f();
        this.k1 = j;
        this.r1 = -9223372036854775807L;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
        this.n1 = false;
        this.o1 = false;
        this.l1 = true;
    }

    @Override // th0
    public final void t() {
        hm6 hm6Var;
        ((k50) ((jc3) this.c1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (hm6Var = this.d1) == null) {
            return;
        }
        hm6Var.b();
    }

    @Override // qq6
    public final void u0() {
        try {
            ((jc3) this.c1).t();
            long j = this.P0.h;
            if (j != -9223372036854775807L) {
                this.r1 = j;
            }
        } catch (u40 e) {
            throw e(e, e.c, e.b, this.x0 ? 5003 : 5002);
        }
    }

    @Override // th0
    public final void v() {
        v40 v40Var = this.c1;
        this.n1 = false;
        this.o1 = false;
        this.r1 = -9223372036854775807L;
        try {
            try {
                this.x0 = false;
                v0();
                t0();
            } finally {
                zt2.C(this.X, null);
                this.X = null;
            }
        } finally {
            if (this.m1) {
                this.m1 = false;
                ((jc3) v40Var).w();
            }
        }
    }

    @Override // th0
    public final void w() {
        ((jc3) this.c1).r();
        this.q1 = true;
    }

    @Override // th0
    public final void x() {
        M0();
        this.q1 = false;
        ((jc3) this.c1).q();
        this.o1 = false;
        this.s1 = -9223372036854775807L;
        this.t1 = false;
    }

    @Override // th0
    public final hq6 h() {
        return this;
    }
}
