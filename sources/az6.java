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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class az6 extends gz6 implements xy6 {
    public final Context d1;
    public final yk2 e1;
    public final r50 f1;
    public final iu6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public ew4 l1;
    public ew4 m1;
    public long n1;
    public boolean o1;
    public boolean p1;
    public boolean q1;
    public boolean r1;
    public int s1;
    public boolean t1;
    public long u1;
    public long v1;
    public boolean w1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az6(Context context, yy6 yy6Var, Handler handler, pc4 pc4Var, r50 r50Var) {
        super(context.getApplicationContext(), 1, yy6Var);
        iu6 iu6Var = Build.VERSION.SDK_INT >= 35 ? new iu6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = r50Var;
        this.g1 = iu6Var;
        this.s1 = -1000;
        this.e1 = new yk2(handler, pc4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static hp9 L0(ew4 ew4Var, boolean z, r50 r50Var) {
        if (ew4Var.t == null) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        if (((te3) r50Var).j(ew4Var) != 0) {
            List e = mz6.e("audio/raw", false, false);
            dz6 dz6Var = e.isEmpty() ? null : (dz6) e.get(0);
            if (dz6Var != null) {
                return uz5.u(dz6Var);
            }
        }
        return mz6.g(ew4Var, z, false);
    }

    @Override // gz6
    public final boolean E0(ew4 ew4Var) {
        oq9 oq9Var = this.d;
        oq9Var.getClass();
        if (oq9Var.a != 0) {
            int J0 = J0(ew4Var);
            if ((J0 & 512) != 0) {
                oq9 oq9Var2 = this.d;
                oq9Var2.getClass();
                if (oq9Var2.a == 2 || (J0 & 1024) != 0 || (ew4Var.R == 0 && ew4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((te3) this.f1).j(ew4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (dz6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // gz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(ew4 ew4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int c = le9.c(1, 0, 0, 0);
        if (!ns7.i(ew4Var.t)) {
            return le9.c(0, 0, 0, 0);
        }
        int i2 = ew4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        r50 r50Var = this.f1;
        if (z4) {
            if (z3) {
                List e = mz6.e("audio/raw", false, false);
            }
            i = J0(ew4Var);
            if (((te3) r50Var).j(ew4Var) != 0) {
                return le9.c(4, 8, 32, i);
            }
            if ("audio/raw".equals(ew4Var.t) || ((te3) r50Var).j(ew4Var) != 0) {
                if (((te3) r50Var).j(ovc.I(2, ew4Var.N, ew4Var.P)) != 0) {
                    hp9 L0 = L0(ew4Var, false, r50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return le9.c(2, 0, 0, 0);
                        }
                        dz6 dz6Var = (dz6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = dz6Var.e(context, ew4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                dz6 dz6Var2 = (dz6) L0.get(i4);
                                if (dz6Var2.e(context, ew4Var)) {
                                    z = false;
                                    dz6Var = dz6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && dz6Var.f(ew4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (dz6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return c;
        }
        i = 0;
        if ("audio/raw".equals(ew4Var.t)) {
        }
        if (((te3) r50Var).j(ovc.I(2, ew4Var.N, ew4Var.P)) != 0) {
        }
        return c;
    }

    public final int J0(ew4 ew4Var) {
        c20 a;
        te3 te3Var = (te3) this.f1;
        if (te3Var.a0) {
            a = c20.d;
        } else {
            g20 b = ((g60) te3Var.r).b(te3Var.i(ew4Var));
            b20 b20Var = new b20();
            b20Var.a = b.a;
            b20Var.b = b.b;
            b20Var.c = b.c;
            a = b20Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(dz6 dz6Var, ew4 ew4Var) {
        if ("OMX.google.raw.decoder".equals(dz6Var.a) && Build.VERSION.SDK_INT == 23 && !ovc.T(this.d1)) {
            return -1;
        }
        return ew4Var.u;
    }

    @Override // gz6
    public be3 M(dz6 dz6Var, ew4 ew4Var, ew4 ew4Var2, boolean z) {
        be3 b = dz6Var.b(ew4Var, ew4Var2);
        int i = b.e;
        if (this.a0 == null && E0(ew4Var2)) {
            i |= 32768;
        }
        if (K0(dz6Var, ew4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new be3(dz6Var.a, ew4Var, ew4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((te3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // gz6
    public final ArrayList W(ew4 ew4Var, boolean z) {
        hp9 L0 = L0(ew4Var, z, this.f1);
        HashMap hashMap = mz6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new i11(new hz6(this.d1, ew4Var, (byte) 0), (byte) 6));
        return arrayList;
    }

    @Override // gz6
    public final long X(long j, long j2, boolean z) {
        te3 te3Var = (te3) this.f1;
        boolean z2 = te3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = te3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.u1 - j) / (j() != null ? j().a : 1.0f)) / 2.0f));
            }
        } else if (z2 || this.N0) {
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
    @Override // gz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fq Z(dz6 dz6Var, ew4 ew4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        ew4[] ew4VarArr = this.s;
        ew4VarArr.getClass();
        int K0 = K0(dz6Var, ew4Var);
        String str2 = dz6Var.a;
        int i2 = 0;
        if (ew4VarArr.length != 1) {
            for (ew4 ew4Var2 : ew4VarArr) {
                if (dz6Var.b(ew4Var, ew4Var2).d != 0) {
                    K0 = Math.max(K0, K0(dz6Var, ew4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = h57.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = dz6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = ew4Var.N;
                str = ew4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = ew4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                ud.B(mediaFormat, ew4Var.w);
                ud.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = go2.c(ew4Var);
                    if (c != null) {
                        ud.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        ud.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                r50 r50Var = this.f1;
                if (i3 >= 24) {
                    if (((te3) r50Var).j(ovc.I(4, ew4Var.N, i6)) == 2) {
                        mediaFormat.setInteger("pcm-encoding", 4);
                    }
                }
                if (i3 >= 32) {
                    mediaFormat.setInteger("max-output-channel-count", 99);
                }
                if (i3 >= 35) {
                    mediaFormat.setInteger("importance", Math.max(0, -this.s1));
                }
                if (Objects.equals(str, "audio/iamf")) {
                    k20 k20Var = ((te3) r50Var).r;
                    h10 h10Var = k20Var instanceof g60 ? ((g60) k20Var).g : null;
                    int i7 = 12;
                    if (h10Var == null) {
                        v0e.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        g06 g06Var = rw5.a;
                        uz5 uz5Var = h10Var.d;
                        int size = uz5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = uz5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (rw5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            uz5 uz5Var2 = h10Var.c;
                            int size2 = uz5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = uz5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (rw5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(dz6Var.b) || "audio/raw".equals(str)) ? null : ew4Var;
                return new fq(dz6Var, mediaFormat, ew4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = dz6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = ew4Var.N;
        str = ew4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = ew4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        ud.B(mediaFormat2, ew4Var.w);
        ud.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        r50 r50Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(dz6Var.b) || "audio/raw".equals(str)) ? null : ew4Var;
        return new fq(dz6Var, mediaFormat2, ew4Var, null, mediaCrypto, this.g1);
    }

    @Override // gz6
    public final void a0(xd3 xd3Var) {
        ew4 ew4Var;
        bl2 bl2Var;
        if (Build.VERSION.SDK_INT < 29 || (ew4Var = xd3Var.a) == null || !Objects.equals(ew4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = xd3Var.f;
        byteBuffer.getClass();
        ew4 ew4Var2 = xd3Var.a;
        ew4Var2.getClass();
        int i = ew4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            te3 te3Var = (te3) this.f1;
            e60 e60Var = te3Var.t;
            if (e60Var == null || !e60Var.c() || (bl2Var = te3Var.p) == null || !((j20) bl2Var.e).k) {
                return;
            }
            te3Var.t.d(i, i2);
        }
    }

    @Override // xy6
    public final void b(bv8 bv8Var) {
        ((te3) this.f1).C(bv8Var);
    }

    @Override // gz6, qi0, zv8
    public final void d(int i, Object obj) {
        iu6 iu6Var;
        r50 r50Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            te3 te3Var = (te3) r50Var;
            if (te3Var.K != floatValue) {
                te3Var.K = floatValue;
                if (te3Var.p()) {
                    te3Var.t.a.setVolume(te3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            e10 e10Var = (e10) obj;
            e10Var.getClass();
            te3 te3Var2 = (te3) r50Var;
            if (te3Var2.u.equals(e10Var)) {
                return;
            }
            te3Var2.u = e10Var;
            if (te3Var2.Y) {
                return;
            }
            te3Var2.v();
            return;
        }
        if (i == 6) {
            pc0 pc0Var = (pc0) obj;
            pc0Var.getClass();
            ((te3) r50Var).A(pc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            te3 te3Var3 = (te3) r50Var;
            te3Var3.W = audioDeviceInfo;
            e60 e60Var = te3Var3.t;
            if (e60Var != null) {
                e60Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            zy6 zy6Var = this.f0;
            if (zy6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            zy6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            te3 te3Var4 = (te3) r50Var;
            te3Var4.y = ((Boolean) obj).booleanValue();
            se3 se3Var = new se3(te3Var4.E() ? bv8.d : te3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (te3Var4.p()) {
                te3Var4.v = se3Var;
                return;
            } else {
                te3Var4.w = se3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((te3) r50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (iu6Var = this.g1) == null) {
                return;
            }
            iu6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((te3) r50Var).y((k20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        te3 te3Var5 = (te3) r50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (te3Var5.X != intValue2) {
            te3Var5.X = intValue2;
            te3Var5.v();
        }
    }

    @Override // gz6
    public final void g0(Exception exc) {
        v0e.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new c50(yk2Var, exc, (byte) 0));
        }
    }

    @Override // gz6
    public final void h0(long j, long j2, String str) {
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new g50((Object) yk2Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // qi0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // gz6
    public final void i0(eo2 eo2Var) {
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new n40(yk2Var, eo2Var, (byte) 3));
        }
    }

    @Override // xy6
    public final bv8 j() {
        return ((te3) this.f1).x;
    }

    @Override // gz6
    public final void j0(String str) {
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new n40(yk2Var, str, (byte) 2));
        }
    }

    @Override // gz6
    public final be3 k0(bb4 bb4Var) {
        ew4 ew4Var = (ew4) bb4Var.c;
        ew4Var.getClass();
        this.l1 = ew4Var;
        be3 k0 = super.k0(bb4Var);
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        if (handler != null) {
            handler.post(new e47(yk2Var, ew4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // qi0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        te3 te3Var = (te3) this.f1;
        if (te3Var.p()) {
            return te3Var.O && !te3Var.n();
        }
        return true;
    }

    @Override // gz6
    public final void l0(ew4 ew4Var, MediaFormat mediaFormat) {
        int integer;
        ew4 ew4Var2 = this.m1;
        rz5 rz5Var = null;
        if (ew4Var2 != null) {
            ew4Var = ew4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = ew4Var.t;
            int i = ew4Var.N;
            int H = "audio/raw".equals(str) ? ew4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? ovc.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = ew4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            dw4 dw4Var = new dw4();
            dw4Var.s = ns7.n("audio/raw");
            dw4Var.P = H;
            dw4Var.Q = ew4Var.R;
            dw4Var.R = ew4Var.S;
            dw4Var.l = ew4Var.m;
            dw4Var.a = ew4Var.a;
            dw4Var.b = ew4Var.b;
            dw4Var.c = uz5.q(ew4Var.c);
            dw4Var.d = ew4Var.d;
            dw4Var.e = ew4Var.e;
            dw4Var.f = ew4Var.f;
            dw4Var.M = integer2;
            dw4Var.N = i2;
            dw4Var.O = mediaFormat.getInteger("sample-rate");
            ew4Var = new ew4(dw4Var);
            boolean z = this.j1;
            int i3 = ew4Var.N;
            if (z && i3 == 6 && i < 6) {
                nif.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            tr7.i("cannot store more than MAX_VALUE elements");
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
                rz5Var = i5 == 0 ? rz5.c : new rz5(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    rz5Var = m9d.a;
                } else if (i3 == 5) {
                    rz5Var = m9d.b;
                } else if (i3 == 6) {
                    rz5Var = m9d.c;
                } else if (i3 == 7) {
                    rz5Var = m9d.d;
                } else if (i3 != 8) {
                    rz5 rz5Var2 = m9d.a;
                } else {
                    rz5Var = m9d.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            r50 r50Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    oq9 oq9Var = this.d;
                    oq9Var.getClass();
                    if (oq9Var.a != 0) {
                        oq9 oq9Var2 = this.d;
                        oq9Var2.getClass();
                        byte b = oq9Var2.a;
                        te3 te3Var = (te3) r50Var;
                        nif.q(i8 >= 29);
                        te3Var.i = b;
                    }
                }
                te3 te3Var2 = (te3) r50Var;
                nif.q(i8 >= 29);
                te3Var2.i = (byte) 0;
            }
            zpa zpaVar = new zpa(ew4Var);
            zpaVar.c = rz5Var;
            zpaVar.d = this.J;
            zpaVar.e = this.K;
            ((te3) r50Var).c(zpaVar.i());
            G0(this.g0);
        } catch (m50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // qi0
    public final boolean m() {
        if (((te3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        }
        if (!this.w1 || !this.t1 || !n() || k()) {
            return false;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.v1;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.v1 = elapsedRealtime;
        return true;
    }

    @Override // gz6
    public final void m0(long j) {
        ((te3) this.f1).J = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.o(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // gz6, qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        yk2 yk2Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((te3) this.f1).f();
        } finally {
            super.o();
        }
    }

    @Override // gz6
    public final void o0() {
        ((te3) this.f1).G = true;
    }

    @Override // xy6
    public final long p() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // qi0
    public final void q(boolean z, boolean z2) {
        ud3 ud3Var = new ud3();
        this.R0 = ud3Var;
        yk2 yk2Var = this.e1;
        Handler handler = (Handler) yk2Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new d50(yk2Var, ud3Var, b));
        }
        oq9 oq9Var = this.d;
        oq9Var.getClass();
        boolean z3 = oq9Var.b;
        r50 r50Var = this.f1;
        if (z3) {
            te3 te3Var = (te3) r50Var;
            nif.q(te3Var.S);
            if (!te3Var.Y) {
                te3Var.Y = true;
                te3Var.v();
            }
        } else {
            te3 te3Var2 = (te3) r50Var;
            if (te3Var2.Y) {
                te3Var2.Y = false;
                te3Var2.v();
            }
        }
        wv8 wv8Var = this.f;
        wv8Var.getClass();
        te3 te3Var3 = (te3) r50Var;
        te3Var3.m = wv8Var;
        dzb dzbVar = this.h;
        dzbVar.getClass();
        ((g60) te3Var3.r).f = dzbVar;
        te3Var3.n = new hn4(this, (byte) 16);
    }

    @Override // xy6
    public final boolean r() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // gz6
    public final boolean r0(long j, long j2, zy6 zy6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, ew4 ew4Var) {
        az6 az6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            zy6Var.getClass();
            zy6Var.g(i);
            return true;
        }
        if (z) {
            if (zy6Var != null) {
                zy6Var.g(i);
            }
            this.R0.f += i3;
            ((te3) this.f1).G = true;
            return true;
        }
        try {
            try {
                az6Var = this;
                try {
                    bg bgVar = new bg(az6Var, byteBuffer, j3, i3);
                    if (zy6Var != null) {
                        zy6Var.m(bgVar);
                    } else {
                        bgVar.run();
                    }
                    if (!az6Var.h1.get()) {
                        az6Var.u1 = j3;
                        return false;
                    }
                    if (zy6Var != null) {
                        zy6Var.g(i);
                    }
                    az6Var.R0.e += i3;
                    return true;
                } catch (n50 e) {
                    e = e;
                    n50 n50Var = e;
                    ew4 ew4Var2 = az6Var.l1;
                    if (az6Var.A0) {
                        oq9 oq9Var = az6Var.d;
                        oq9Var.getClass();
                        if (oq9Var.a != 0) {
                            i5 = 5004;
                            throw az6Var.e(n50Var, ew4Var2, n50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw az6Var.e(n50Var, ew4Var2, n50Var.a, i5);
                } catch (q50 e2) {
                    e = e2;
                    q50 q50Var = e;
                    if (az6Var.A0) {
                        oq9 oq9Var2 = az6Var.d;
                        oq9Var2.getClass();
                        if (oq9Var2.a != 0) {
                            i4 = 5003;
                            throw az6Var.e(q50Var, ew4Var, q50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw az6Var.e(q50Var, ew4Var, q50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                ffa.o(e4);
                return false;
            }
        } catch (n50 e5) {
            e = e5;
            az6Var = this;
        } catch (q50 e6) {
            e = e6;
            az6Var = this;
        }
    }

    @Override // gz6, qi0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((te3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // qi0
    public final void t() {
        iu6 iu6Var;
        ((g60) ((te3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (iu6Var = this.g1) == null) {
            return;
        }
        iu6Var.b();
    }

    @Override // gz6
    public final void u0() {
        try {
            ((te3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (q50 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // qi0
    public final void v() {
        r50 r50Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                xv2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((te3) r50Var).w();
            }
        }
    }

    @Override // qi0
    public final void w() {
        ((te3) this.f1).r();
        this.t1 = true;
    }

    @Override // qi0
    public final void x() {
        M0();
        this.t1 = false;
        ((te3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // qi0
    public final xy6 h() {
        return this;
    }
}
