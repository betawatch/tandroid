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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class pz6 extends vz6 implements mz6 {
    public final Context d1;
    public final ea7 e1;
    public final p60 f1;
    public final jv6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public bx4 l1;
    public bx4 m1;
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
    public pz6(Context context, nz6 nz6Var, Handler handler, md4 md4Var, p60 p60Var) {
        super(context.getApplicationContext(), 1, nz6Var);
        jv6 jv6Var = Build.VERSION.SDK_INT >= 35 ? new jv6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = p60Var;
        this.g1 = jv6Var;
        this.s1 = -1000;
        this.e1 = new ea7(handler, md4Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static up9 L0(bx4 bx4Var, boolean z, p60 p60Var) {
        if (bx4Var.t == null) {
            uv4 uv4Var = r06.b;
            return up9.e;
        }
        if (((nf3) p60Var).j(bx4Var) != 0) {
            List e = b07.e("audio/raw", false, false);
            sz6 sz6Var = e.isEmpty() ? null : (sz6) e.get(0);
            if (sz6Var != null) {
                return r06.u(sz6Var);
            }
        }
        return b07.g(bx4Var, z, false);
    }

    @Override // vz6
    public final boolean E0(bx4 bx4Var) {
        br9 br9Var = this.d;
        br9Var.getClass();
        if (br9Var.a != 0) {
            int J0 = J0(bx4Var);
            if ((J0 & 512) != 0) {
                br9 br9Var2 = this.d;
                br9Var2.getClass();
                if (br9Var2.a == 2 || (J0 & 1024) != 0 || (bx4Var.R == 0 && bx4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((nf3) this.f1).j(bx4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (sz6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // vz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(bx4 bx4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = dd9.b(1, 0, 0, 0);
        if (!ht7.i(bx4Var.t)) {
            return dd9.b(0, 0, 0, 0);
        }
        int i2 = bx4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        p60 p60Var = this.f1;
        if (z4) {
            if (z3) {
                List e = b07.e("audio/raw", false, false);
            }
            i = J0(bx4Var);
            if (((nf3) p60Var).j(bx4Var) != 0) {
                return dd9.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(bx4Var.t) || ((nf3) p60Var).j(bx4Var) != 0) {
                if (((nf3) p60Var).j(ufe.I(2, bx4Var.N, bx4Var.P)) != 0) {
                    up9 L0 = L0(bx4Var, false, p60Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return dd9.b(2, 0, 0, 0);
                        }
                        sz6 sz6Var = (sz6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = sz6Var.e(context, bx4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                sz6 sz6Var2 = (sz6) L0.get(i4);
                                if (sz6Var2.e(context, bx4Var)) {
                                    z = false;
                                    sz6Var = sz6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && sz6Var.f(bx4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (sz6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(bx4Var.t)) {
        }
        if (((nf3) p60Var).j(ufe.I(2, bx4Var.N, bx4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(bx4 bx4Var) {
        b30 a;
        nf3 nf3Var = (nf3) this.f1;
        if (nf3Var.a0) {
            a = b30.d;
        } else {
            f30 b = ((e70) nf3Var.r).b(nf3Var.i(bx4Var));
            a30 a30Var = new a30();
            a30Var.a = b.a;
            a30Var.b = b.b;
            a30Var.c = b.c;
            a = a30Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(sz6 sz6Var, bx4 bx4Var) {
        if ("OMX.google.raw.decoder".equals(sz6Var.a) && Build.VERSION.SDK_INT == 23 && !ufe.T(this.d1)) {
            return -1;
        }
        return bx4Var.u;
    }

    @Override // vz6
    public we3 M(sz6 sz6Var, bx4 bx4Var, bx4 bx4Var2, boolean z) {
        we3 b = sz6Var.b(bx4Var, bx4Var2);
        int i = b.e;
        if (this.a0 == null && E0(bx4Var2)) {
            i |= 32768;
        }
        if (K0(sz6Var, bx4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new we3(sz6Var.a, bx4Var, bx4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((nf3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // vz6
    public final ArrayList W(bx4 bx4Var, boolean z) {
        up9 L0 = L0(bx4Var, z, this.f1);
        HashMap hashMap = b07.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new b21(new wz6(this.d1, bx4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // vz6
    public final long X(long j, long j2, boolean z) {
        nf3 nf3Var = (nf3) this.f1;
        boolean z2 = nf3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = nf3Var.g();
            if (this.r1 && z2 && g != -9223372036854775807L) {
                return Math.max(10000L, (long) ((Math.min(g, this.u1 - j) / (k() != null ? k().a : 1.0f)) / 2.0f));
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
    @Override // vz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dr Z(sz6 sz6Var, bx4 bx4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        bx4[] bx4VarArr = this.s;
        bx4VarArr.getClass();
        int K0 = K0(sz6Var, bx4Var);
        String str2 = sz6Var.a;
        int i2 = 0;
        if (bx4VarArr.length != 1) {
            for (bx4 bx4Var2 : bx4VarArr) {
                if (sz6Var.b(bx4Var, bx4Var2).d != 0) {
                    K0 = Math.max(K0, K0(sz6Var, bx4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = y57.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = sz6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = bx4Var.N;
                str = bx4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = bx4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                te.B(mediaFormat, bx4Var.w);
                te.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = zo2.c(bx4Var);
                    if (c != null) {
                        te.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        te.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                p60 p60Var = this.f1;
                if (i3 >= 24) {
                    if (((nf3) p60Var).j(ufe.I(4, bx4Var.N, i6)) == 2) {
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
                    j30 j30Var = ((nf3) p60Var).r;
                    f20 f20Var = j30Var instanceof e70 ? ((e70) j30Var).g : null;
                    int i7 = 12;
                    if (f20Var == null) {
                        flf.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        d16 d16Var = nx5.a;
                        r06 r06Var = f20Var.d;
                        int size = r06Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = r06Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (nx5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            r06 r06Var2 = f20Var.c;
                            int size2 = r06Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = r06Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (nx5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(sz6Var.b) || "audio/raw".equals(str)) ? null : bx4Var;
                return new dr(sz6Var, mediaFormat, bx4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = sz6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = bx4Var.N;
        str = bx4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = bx4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        te.B(mediaFormat2, bx4Var.w);
        te.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        p60 p60Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(sz6Var.b) || "audio/raw".equals(str)) ? null : bx4Var;
        return new dr(sz6Var, mediaFormat2, bx4Var, null, mediaCrypto, this.g1);
    }

    @Override // mz6
    public final void a(jv8 jv8Var) {
        ((nf3) this.f1).C(jv8Var);
    }

    @Override // vz6
    public final void a0(se3 se3Var) {
        bx4 bx4Var;
        ul2 ul2Var;
        if (Build.VERSION.SDK_INT < 29 || (bx4Var = se3Var.a) == null || !Objects.equals(bx4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = se3Var.f;
        byteBuffer.getClass();
        bx4 bx4Var2 = se3Var.a;
        bx4Var2.getClass();
        int i = bx4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            nf3 nf3Var = (nf3) this.f1;
            c70 c70Var = nf3Var.t;
            if (c70Var == null || !c70Var.c() || (ul2Var = nf3Var.p) == null || !((i30) ul2Var.e).k) {
                return;
            }
            nf3Var.t.d(i, i2);
        }
    }

    @Override // vz6, nj0, hw8
    public final void d(int i, Object obj) {
        jv6 jv6Var;
        p60 p60Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            nf3 nf3Var = (nf3) p60Var;
            if (nf3Var.K != floatValue) {
                nf3Var.K = floatValue;
                if (nf3Var.p()) {
                    nf3Var.t.a.setVolume(nf3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            c20 c20Var = (c20) obj;
            c20Var.getClass();
            nf3 nf3Var2 = (nf3) p60Var;
            if (nf3Var2.u.equals(c20Var)) {
                return;
            }
            nf3Var2.u = c20Var;
            if (nf3Var2.Y) {
                return;
            }
            nf3Var2.v();
            return;
        }
        if (i == 6) {
            nd0 nd0Var = (nd0) obj;
            nd0Var.getClass();
            ((nf3) p60Var).A(nd0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            nf3 nf3Var3 = (nf3) p60Var;
            nf3Var3.W = audioDeviceInfo;
            c70 c70Var = nf3Var3.t;
            if (c70Var != null) {
                c70Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            oz6 oz6Var = this.f0;
            if (oz6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            oz6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            nf3 nf3Var4 = (nf3) p60Var;
            nf3Var4.y = ((Boolean) obj).booleanValue();
            mf3 mf3Var = new mf3(nf3Var4.E() ? jv8.d : nf3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (nf3Var4.p()) {
                nf3Var4.v = mf3Var;
                return;
            } else {
                nf3Var4.w = mf3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((nf3) p60Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (jv6Var = this.g1) == null) {
                return;
            }
            jv6Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.d(i, obj);
                return;
            } else {
                obj.getClass();
                ((nf3) p60Var).y((j30) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        nf3 nf3Var5 = (nf3) p60Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (nf3Var5.X != intValue2) {
            nf3Var5.X = intValue2;
            nf3Var5.v();
        }
    }

    @Override // vz6
    public final void g0(Exception exc) {
        flf.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        ea7 ea7Var = this.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new a60(ea7Var, exc, (byte) 0));
        }
    }

    @Override // vz6
    public final void h0(long j, long j2, String str) {
        ea7 ea7Var = this.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new e60((Object) ea7Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // nj0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // vz6
    public final void i0(xo2 xo2Var) {
        ea7 ea7Var = this.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new y20(ea7Var, xo2Var, (byte) 4));
        }
    }

    @Override // vz6
    public final void j0(String str) {
        ea7 ea7Var = this.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new y20(ea7Var, str, (byte) 3));
        }
    }

    @Override // mz6
    public final jv8 k() {
        return ((nf3) this.f1).x;
    }

    @Override // vz6
    public final we3 k0(si4 si4Var) {
        bx4 bx4Var = (bx4) si4Var.c;
        bx4Var.getClass();
        this.l1 = bx4Var;
        we3 k0 = super.k0(si4Var);
        ea7 ea7Var = this.e1;
        Handler handler = (Handler) ea7Var.b;
        if (handler != null) {
            handler.post(new t47(ea7Var, bx4Var, k0, (byte) 12));
        }
        return k0;
    }

    @Override // nj0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        nf3 nf3Var = (nf3) this.f1;
        if (nf3Var.p()) {
            return nf3Var.O && !nf3Var.n();
        }
        return true;
    }

    @Override // vz6
    public final void l0(bx4 bx4Var, MediaFormat mediaFormat) {
        int integer;
        bx4 bx4Var2 = this.m1;
        o06 o06Var = null;
        if (bx4Var2 != null) {
            bx4Var = bx4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = bx4Var.t;
            int i = bx4Var.N;
            int H = "audio/raw".equals(str) ? bx4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? ufe.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = bx4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            ax4 ax4Var = new ax4();
            ax4Var.s = ht7.n("audio/raw");
            ax4Var.P = H;
            ax4Var.Q = bx4Var.R;
            ax4Var.R = bx4Var.S;
            ax4Var.l = bx4Var.m;
            ax4Var.a = bx4Var.a;
            ax4Var.b = bx4Var.b;
            ax4Var.c = r06.q(bx4Var.c);
            ax4Var.d = bx4Var.d;
            ax4Var.e = bx4Var.e;
            ax4Var.f = bx4Var.f;
            ax4Var.M = integer2;
            ax4Var.N = i2;
            ax4Var.O = mediaFormat.getInteger("sample-rate");
            bx4Var = new bx4(ax4Var);
            boolean z = this.j1;
            int i3 = bx4Var.N;
            if (z && i3 == 6 && i < 6) {
                v2h.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            ns7.j("cannot store more than MAX_VALUE elements");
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
                o06Var = i5 == 0 ? o06.c : new o06(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    o06Var = rte.a;
                } else if (i3 == 5) {
                    o06Var = rte.b;
                } else if (i3 == 6) {
                    o06Var = rte.c;
                } else if (i3 == 7) {
                    o06Var = rte.d;
                } else if (i3 != 8) {
                    o06 o06Var2 = rte.a;
                } else {
                    o06Var = rte.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            p60 p60Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    br9 br9Var = this.d;
                    br9Var.getClass();
                    if (br9Var.a != 0) {
                        br9 br9Var2 = this.d;
                        br9Var2.getClass();
                        byte b = br9Var2.a;
                        nf3 nf3Var = (nf3) p60Var;
                        v2h.q(i8 >= 29);
                        nf3Var.i = b;
                    }
                }
                nf3 nf3Var2 = (nf3) p60Var;
                v2h.q(i8 >= 29);
                nf3Var2.i = (byte) 0;
            }
            jqa jqaVar = new jqa(bx4Var);
            jqaVar.c = o06Var;
            jqaVar.d = this.J;
            jqaVar.e = this.K;
            ((nf3) p60Var).c(jqaVar.e());
            G0(this.g0);
        } catch (k60 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // nj0
    public final boolean m() {
        if (((nf3) this.f1).n()) {
            this.v1 = -9223372036854775807L;
            this.w1 = true;
            return true;
        }
        if (!this.w1 || !this.t1 || !n() || j()) {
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

    @Override // vz6
    public final void m0(long j) {
        ((nf3) this.f1).J = j;
    }

    @Override // mz6
    public final long o() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // vz6
    public final void o0() {
        ((nf3) this.f1).G = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.f(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // vz6, nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        ea7 ea7Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((nf3) this.f1).f();
        } finally {
            super.p();
        }
    }

    @Override // mz6
    public final boolean q() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // nj0
    public final void r(boolean z, boolean z2) {
        pe3 pe3Var = new pe3();
        this.R0 = pe3Var;
        ea7 ea7Var = this.e1;
        Handler handler = (Handler) ea7Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new b60(ea7Var, pe3Var, b));
        }
        br9 br9Var = this.d;
        br9Var.getClass();
        boolean z3 = br9Var.b;
        p60 p60Var = this.f1;
        if (z3) {
            nf3 nf3Var = (nf3) p60Var;
            v2h.q(nf3Var.S);
            if (!nf3Var.Y) {
                nf3Var.Y = true;
                nf3Var.v();
            }
        } else {
            nf3 nf3Var2 = (nf3) p60Var;
            if (nf3Var2.Y) {
                nf3Var2.Y = false;
                nf3Var2.v();
            }
        }
        ew8 ew8Var = this.f;
        ew8Var.getClass();
        nf3 nf3Var3 = (nf3) p60Var;
        nf3Var3.m = ew8Var;
        rzb rzbVar = this.h;
        rzbVar.getClass();
        ((e70) nf3Var3.r).f = rzbVar;
        nf3Var3.n = new jc5(this, (byte) 8);
    }

    @Override // vz6
    public final boolean r0(long j, long j2, oz6 oz6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, bx4 bx4Var) {
        pz6 pz6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            oz6Var.getClass();
            oz6Var.i(i);
            return true;
        }
        if (z) {
            if (oz6Var != null) {
                oz6Var.i(i);
            }
            this.R0.f += i3;
            ((nf3) this.f1).G = true;
            return true;
        }
        try {
            try {
                pz6Var = this;
                try {
                    ah ahVar = new ah(pz6Var, byteBuffer, j3, i3);
                    if (oz6Var != null) {
                        oz6Var.o(ahVar);
                    } else {
                        ahVar.run();
                    }
                    if (!pz6Var.h1.get()) {
                        pz6Var.u1 = j3;
                        return false;
                    }
                    if (oz6Var != null) {
                        oz6Var.i(i);
                    }
                    pz6Var.R0.e += i3;
                    return true;
                } catch (l60 e) {
                    e = e;
                    l60 l60Var = e;
                    bx4 bx4Var2 = pz6Var.l1;
                    if (pz6Var.A0) {
                        br9 br9Var = pz6Var.d;
                        br9Var.getClass();
                        if (br9Var.a != 0) {
                            i5 = 5004;
                            throw pz6Var.e(l60Var, bx4Var2, l60Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw pz6Var.e(l60Var, bx4Var2, l60Var.a, i5);
                } catch (o60 e2) {
                    e = e2;
                    o60 o60Var = e;
                    if (pz6Var.A0) {
                        br9 br9Var2 = pz6Var.d;
                        br9Var2.getClass();
                        if (br9Var2.a != 0) {
                            i4 = 5003;
                            throw pz6Var.e(o60Var, bx4Var, o60Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw pz6Var.e(o60Var, bx4Var, o60Var.b, i4);
                }
            } catch (l60 e3) {
                e = e3;
                pz6Var = this;
            } catch (o60 e4) {
                e = e4;
                pz6Var = this;
            }
        } catch (RuntimeException e5) {
            throw e5;
        } catch (Exception e6) {
            pfa.r(e6);
            return false;
        }
    }

    @Override // vz6, nj0
    public final void s(long j, boolean z, boolean z2) {
        super.s(j, z, z2);
        ((nf3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // nj0
    public final void t() {
        jv6 jv6Var;
        ((e70) ((nf3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (jv6Var = this.g1) == null) {
            return;
        }
        jv6Var.b();
    }

    @Override // vz6
    public final void u0() {
        try {
            ((nf3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (o60 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // nj0
    public final void v() {
        p60 p60Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                rw2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((nf3) p60Var).w();
            }
        }
    }

    @Override // nj0
    public final void w() {
        ((nf3) this.f1).r();
        this.t1 = true;
    }

    @Override // nj0
    public final void x() {
        M0();
        this.t1 = false;
        ((nf3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // nj0
    public final mz6 h() {
        return this;
    }
}
