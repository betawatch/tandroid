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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class pq6 extends vq6 implements mq6 {
    public final Context d1;
    public final e17 e1;
    public final v50 f1;
    public final hm6 g1;
    public final AtomicBoolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public qq4 l1;
    public qq4 m1;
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
    public pq6(Context context, nq6 nq6Var, Handler handler, y74 y74Var, v50 v50Var) {
        super(context.getApplicationContext(), 1, nq6Var);
        hm6 hm6Var = Build.VERSION.SDK_INT >= 35 ? new hm6() : null;
        this.d1 = context.getApplicationContext();
        this.f1 = v50Var;
        this.g1 = hm6Var;
        this.s1 = -1000;
        this.e1 = new e17(handler, y74Var);
        this.h1 = new AtomicBoolean();
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    public static wd9 L0(qq4 qq4Var, boolean z, v50 v50Var) {
        if (qq4Var.t == null) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        if (((db3) v50Var).j(qq4Var) != 0) {
            List e = br6.e("audio/raw", false, false);
            sq6 sq6Var = e.isEmpty() ? null : (sq6) e.get(0);
            if (sq6Var != null) {
                return vr5.u(sq6Var);
            }
        }
        return br6.g(qq4Var, z, false);
    }

    @Override // vq6
    public final boolean E0(qq4 qq4Var) {
        df9 df9Var = this.d;
        df9Var.getClass();
        if (df9Var.a != 0) {
            int J0 = J0(qq4Var);
            if ((J0 & 512) != 0) {
                df9 df9Var2 = this.d;
                df9Var2.getClass();
                if (df9Var2.a == 2 || (J0 & 1024) != 0 || (qq4Var.R == 0 && qq4Var.S == 0)) {
                    return true;
                }
            }
        }
        return ((db3) this.f1).j(qq4Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if ((r4.isEmpty() ? null : (sq6) r4.get(0)) != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    @Override // vq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F0(qq4 qq4Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int b = dd8.b(1, 0, 0, 0);
        if (!rj7.i(qq4Var.t)) {
            return dd8.b(0, 0, 0, 0);
        }
        int i2 = qq4Var.X;
        boolean z3 = i2 != 0;
        boolean z4 = i2 == 0 || i2 == 2;
        int i3 = 8;
        v50 v50Var = this.f1;
        if (z4) {
            if (z3) {
                List e = br6.e("audio/raw", false, false);
            }
            i = J0(qq4Var);
            if (((db3) v50Var).j(qq4Var) != 0) {
                return dd8.b(4, 8, 32, i);
            }
            if ("audio/raw".equals(qq4Var.t) || ((db3) v50Var).j(qq4Var) != 0) {
                if (((db3) v50Var).j(pjf.I(2, qq4Var.N, qq4Var.P)) != 0) {
                    wd9 L0 = L0(qq4Var, false, v50Var);
                    if (!L0.isEmpty()) {
                        if (!z4) {
                            return dd8.b(2, 0, 0, 0);
                        }
                        sq6 sq6Var = (sq6) L0.get(0);
                        Context context = this.d1;
                        boolean e2 = sq6Var.e(context, qq4Var);
                        if (!e2) {
                            for (int i4 = 1; i4 < L0.d; i4++) {
                                sq6 sq6Var2 = (sq6) L0.get(i4);
                                if (sq6Var2.e(context, qq4Var)) {
                                    z = false;
                                    sq6Var = sq6Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i5 = z2 ? 4 : 3;
                        if (z2 && sq6Var.f(qq4Var)) {
                            i3 = 16;
                        }
                        return i5 | i3 | 32 | (sq6Var.g ? 64 : 0) | (z ? 128 : 0) | i;
                    }
                }
            }
            return b;
        }
        i = 0;
        if ("audio/raw".equals(qq4Var.t)) {
        }
        if (((db3) v50Var).j(pjf.I(2, qq4Var.N, qq4Var.P)) != 0) {
        }
        return b;
    }

    public final int J0(qq4 qq4Var) {
        h20 a;
        db3 db3Var = (db3) this.f1;
        if (db3Var.a0) {
            a = h20.d;
        } else {
            l20 b = ((k60) db3Var.r).b(db3Var.i(qq4Var));
            g20 g20Var = new g20();
            g20Var.a = b.a;
            g20Var.b = b.b;
            g20Var.c = b.c;
            a = g20Var.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : 512;
        return a.c ? i | 2048 : i;
    }

    public final int K0(sq6 sq6Var, qq4 qq4Var) {
        if ("OMX.google.raw.decoder".equals(sq6Var.a) && Build.VERSION.SDK_INT == 23 && !pjf.T(this.d1)) {
            return -1;
        }
        return qq4Var.u;
    }

    @Override // vq6
    public ma3 M(sq6 sq6Var, qq4 qq4Var, qq4 qq4Var2, boolean z) {
        ma3 b = sq6Var.b(qq4Var, qq4Var2);
        int i = b.e;
        if (this.a0 == null && E0(qq4Var2)) {
            i |= 32768;
        }
        if (K0(sq6Var, qq4Var2) > this.i1) {
            i |= 64;
        }
        int i2 = i;
        return new ma3(sq6Var.a, qq4Var, qq4Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public final void M0() {
        l();
        long h = ((db3) this.f1).h();
        if (h != Long.MIN_VALUE) {
            if (!this.o1) {
                h = Math.max(this.n1, h);
            }
            this.n1 = h;
            this.o1 = false;
        }
    }

    @Override // vq6
    public final ArrayList W(qq4 qq4Var, boolean z) {
        wd9 L0 = L0(qq4Var, z, this.f1);
        HashMap hashMap = br6.a;
        ArrayList arrayList = new ArrayList(L0);
        Collections.sort(arrayList, new q01(new wq6(this.d1, qq4Var, (byte) 0), (byte) 7));
        return arrayList;
    }

    @Override // vq6
    public final long X(long j, long j2, boolean z) {
        db3 db3Var = (db3) this.f1;
        boolean z2 = db3Var.n() && this.u1 != -9223372036854775807L;
        if (this.t1) {
            long g = db3Var.g();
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
    @Override // vq6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sq Z(sq6 sq6Var, qq4 qq4Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        String str;
        int i;
        qq4[] qq4VarArr = this.s;
        qq4VarArr.getClass();
        int K0 = K0(sq6Var, qq4Var);
        String str2 = sq6Var.a;
        int i2 = 0;
        if (qq4VarArr.length != 1) {
            for (qq4 qq4Var2 : qq4VarArr) {
                if (sq6Var.b(qq4Var, qq4Var2).d != 0) {
                    K0 = Math.max(K0, K0(sq6Var, qq4Var2));
                }
            }
        }
        this.i1 = K0;
        HashSet hashSet = xw6.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str2) && "samsung".equals(Build.MANUFACTURER)) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("herolte") || str3.startsWith("heroqlte")) {
                z = true;
                this.j1 = z;
                this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
                String str4 = sq6Var.c;
                int i4 = this.i1;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("mime", str4);
                int i5 = qq4Var.N;
                str = qq4Var.t;
                mediaFormat.setInteger("channel-count", i5);
                int i6 = qq4Var.P;
                mediaFormat.setInteger("sample-rate", i6);
                re.B(mediaFormat, qq4Var.w);
                re.s(mediaFormat, "max-input-size", i4);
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
                    Pair c = zk2.c(qq4Var);
                    if (c != null) {
                        re.s(mediaFormat, "profile", ((Integer) c.first).intValue());
                        re.s(mediaFormat, "level", ((Integer) c.second).intValue());
                    }
                    if (i3 <= 28) {
                        mediaFormat.setInteger("ac4-is-sync", 1);
                    }
                }
                v50 v50Var = this.f1;
                if (i3 >= 24) {
                    if (((db3) v50Var).j(pjf.I(4, qq4Var.N, i6)) == 2) {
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
                    p20 p20Var = ((db3) v50Var).r;
                    l10 l10Var = p20Var instanceof k60 ? ((k60) p20Var).g : null;
                    int i7 = 12;
                    if (l10Var == null) {
                        log.g("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                        mediaFormat.setInteger("channel-mask", 12);
                        mediaFormat.setInteger("max-output-channel-count", 2);
                    } else {
                        hs5 hs5Var = vo5.a;
                        vr5 vr5Var = l10Var.d;
                        int size = vr5Var.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size) {
                                i = 0;
                                break;
                            }
                            Object obj = vr5Var.get(i8);
                            i8++;
                            Integer num = (Integer) obj;
                            i = num.intValue();
                            if (vo5.a.contains(num)) {
                                break;
                            }
                        }
                        if (i != 0) {
                            i7 = i;
                        } else {
                            vr5 vr5Var2 = l10Var.c;
                            int size2 = vr5Var2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size2) {
                                    break;
                                }
                                Object obj2 = vr5Var2.get(i9);
                                i9++;
                                Integer num2 = (Integer) obj2;
                                int intValue = num2.intValue();
                                if (vo5.a.contains(num2)) {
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
                this.m1 = ("audio/raw".equals(sq6Var.b) || "audio/raw".equals(str)) ? null : qq4Var;
                return new sq(sq6Var, mediaFormat, qq4Var, null, mediaCrypto, this.g1);
            }
        }
        z = false;
        this.j1 = z;
        this.k1 = !str2.equals("OMX.google.opus.decoder") || str2.equals("c2.android.opus.decoder") || str2.equals("OMX.google.vorbis.decoder") || str2.equals("c2.android.vorbis.decoder");
        String str42 = sq6Var.c;
        int i42 = this.i1;
        MediaFormat mediaFormat2 = new MediaFormat();
        mediaFormat2.setString("mime", str42);
        int i52 = qq4Var.N;
        str = qq4Var.t;
        mediaFormat2.setInteger("channel-count", i52);
        int i62 = qq4Var.P;
        mediaFormat2.setInteger("sample-rate", i62);
        re.B(mediaFormat2, qq4Var.w);
        re.s(mediaFormat2, "max-input-size", i42);
        mediaFormat2.setInteger("priority", 0);
        if (f != -1.0f) {
        }
        if ("audio/ac4".equals(str)) {
        }
        v50 v50Var2 = this.f1;
        if (i3 >= 24) {
        }
        if (i3 >= 32) {
        }
        if (i3 >= 35) {
        }
        if (Objects.equals(str, "audio/iamf")) {
        }
        K(mediaFormat2);
        this.m1 = ("audio/raw".equals(sq6Var.b) || "audio/raw".equals(str)) ? null : qq4Var;
        return new sq(sq6Var, mediaFormat2, qq4Var, null, mediaCrypto, this.g1);
    }

    @Override // vq6
    public final void a0(ia3 ia3Var) {
        qq4 qq4Var;
        xh2 xh2Var;
        if (Build.VERSION.SDK_INT < 29 || (qq4Var = ia3Var.a) == null || !Objects.equals(qq4Var.t, "audio/opus") || !this.A0) {
            return;
        }
        ByteBuffer byteBuffer = ia3Var.f;
        byteBuffer.getClass();
        qq4 qq4Var2 = ia3Var.a;
        qq4Var2.getClass();
        int i = qq4Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            db3 db3Var = (db3) this.f1;
            i60 i60Var = db3Var.t;
            if (i60Var == null || !i60Var.c() || (xh2Var = db3Var.p) == null || !((o20) xh2Var.e).k) {
                return;
            }
            db3Var.t.d(i, i2);
        }
    }

    @Override // mq6
    public final void b(xk8 xk8Var) {
        ((db3) this.f1).C(xk8Var);
    }

    @Override // vq6, oi0, vl8
    public final void d(int i, Object obj) {
        hm6 hm6Var;
        v50 v50Var = this.f1;
        if (i == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            db3 db3Var = (db3) v50Var;
            if (db3Var.K != floatValue) {
                db3Var.K = floatValue;
                if (db3Var.p()) {
                    db3Var.t.a.setVolume(db3Var.K);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            i10 i10Var = (i10) obj;
            i10Var.getClass();
            db3 db3Var2 = (db3) v50Var;
            if (db3Var2.u.equals(i10Var)) {
                return;
            }
            db3Var2.u = i10Var;
            if (db3Var2.Y) {
                return;
            }
            db3Var2.v();
            return;
        }
        if (i == 6) {
            sc0 sc0Var = (sc0) obj;
            sc0Var.getClass();
            ((db3) v50Var).A(sc0Var);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            db3 db3Var3 = (db3) v50Var;
            db3Var3.W = audioDeviceInfo;
            i60 i60Var = db3Var3.t;
            if (i60Var != null) {
                i60Var.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.s1 = ((Integer) obj).intValue();
            oq6 oq6Var = this.f0;
            if (oq6Var == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.s1));
            oq6Var.setParameters(bundle);
            return;
        }
        if (i == 9) {
            obj.getClass();
            db3 db3Var4 = (db3) v50Var;
            db3Var4.y = ((Boolean) obj).booleanValue();
            cb3 cb3Var = new cb3(db3Var4.E() ? xk8.d : db3Var4.x, -9223372036854775807L, -9223372036854775807L);
            if (db3Var4.p()) {
                db3Var4.v = cb3Var;
                return;
            } else {
                db3Var4.w = cb3Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((db3) v50Var).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (hm6Var = this.g1) == null) {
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
                ((db3) v50Var).y((p20) obj);
                return;
            }
        }
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        db3 db3Var5 = (db3) v50Var;
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (db3Var5.X != intValue2) {
            db3Var5.X = intValue2;
            db3Var5.v();
        }
    }

    @Override // vq6
    public final void g0(Exception exc) {
        log.e("MediaCodecAudioRenderer", "Audio codec error", exc);
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new g50(e17Var, exc, (byte) 0));
        }
    }

    @Override // vq6
    public final void h0(long j, long j2, String str) {
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new k50((Object) e17Var, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // oi0
    public final String i() {
        return "MediaCodecAudioRenderer";
    }

    @Override // vq6
    public final void i0(xk2 xk2Var) {
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new e20(e17Var, xk2Var, (byte) 4));
        }
    }

    @Override // mq6
    public final xk8 j() {
        return ((db3) this.f1).x;
    }

    @Override // vq6
    public final void j0(String str) {
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new e20(e17Var, str, (byte) 3));
        }
    }

    @Override // vq6
    public final ma3 k0(oj3 oj3Var) {
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        this.l1 = qq4Var;
        ma3 k0 = super.k0(oj3Var);
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        if (handler != null) {
            handler.post(new ft6((Object) e17Var, (Object) qq4Var, (Object) k0, (byte) 13));
        }
        return k0;
    }

    @Override // oi0
    public final boolean l() {
        if (!this.N0) {
            return false;
        }
        db3 db3Var = (db3) this.f1;
        if (db3Var.p()) {
            return db3Var.O && !db3Var.n();
        }
        return true;
    }

    @Override // vq6
    public final void l0(qq4 qq4Var, MediaFormat mediaFormat) {
        int integer;
        qq4 qq4Var2 = this.m1;
        sr5 sr5Var = null;
        if (qq4Var2 != null) {
            qq4Var = qq4Var2;
        } else if (this.f0 != null) {
            mediaFormat.getClass();
            String str = qq4Var.t;
            int i = qq4Var.N;
            int H = "audio/raw".equals(str) ? qq4Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? pjf.H(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = qq4Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            pq4 pq4Var = new pq4();
            pq4Var.s = rj7.n("audio/raw");
            pq4Var.P = H;
            pq4Var.Q = qq4Var.R;
            pq4Var.R = qq4Var.S;
            pq4Var.l = qq4Var.m;
            pq4Var.a = qq4Var.a;
            pq4Var.b = qq4Var.b;
            pq4Var.c = vr5.q(qq4Var.c);
            pq4Var.d = qq4Var.d;
            pq4Var.e = qq4Var.e;
            pq4Var.f = qq4Var.f;
            pq4Var.M = integer2;
            pq4Var.N = i2;
            pq4Var.O = mediaFormat.getInteger("sample-rate");
            qq4Var = new qq4(pq4Var);
            boolean z = this.j1;
            int i3 = qq4Var.N;
            if (z && i3 == 6 && i < 6) {
                a7i.c(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            xi7.j("cannot store more than MAX_VALUE elements");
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
                sr5Var = i5 == 0 ? sr5.c : new sr5(iArr, i5);
            } else if (this.k1) {
                if (i3 == 3) {
                    sr5Var = pxf.a;
                } else if (i3 == 5) {
                    sr5Var = pxf.b;
                } else if (i3 == 6) {
                    sr5Var = pxf.c;
                } else if (i3 == 7) {
                    sr5Var = pxf.d;
                } else if (i3 != 8) {
                    sr5 sr5Var2 = pxf.a;
                } else {
                    sr5Var = pxf.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            v50 v50Var = this.f1;
            if (i8 >= 29) {
                if (this.A0) {
                    df9 df9Var = this.d;
                    df9Var.getClass();
                    if (df9Var.a != 0) {
                        df9 df9Var2 = this.d;
                        df9Var2.getClass();
                        byte b = df9Var2.a;
                        db3 db3Var = (db3) v50Var;
                        a7i.q(i8 >= 29);
                        db3Var.i = b;
                    }
                }
                db3 db3Var2 = (db3) v50Var;
                a7i.q(i8 >= 29);
                db3Var2.i = (byte) 0;
            }
            sca scaVar = new sca(qq4Var);
            scaVar.c = sr5Var;
            scaVar.d = this.J;
            scaVar.e = this.K;
            ((db3) v50Var).c(scaVar.e());
            G0(this.g0);
        } catch (q50 e) {
            throw e(e, e.a, false, 5001);
        }
    }

    @Override // oi0
    public final boolean m() {
        if (((db3) this.f1).n()) {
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

    @Override // vq6
    public final void m0(long j) {
        ((db3) this.f1).J = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        r0.e(r3.R0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        throw r1;
     */
    @Override // vq6, oi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        e17 e17Var = this.e1;
        this.p1 = true;
        this.l1 = null;
        this.u1 = -9223372036854775807L;
        this.r1 = false;
        try {
            ((db3) this.f1).f();
        } finally {
            super.o();
        }
    }

    @Override // vq6
    public final void o0() {
        ((db3) this.f1).G = true;
    }

    @Override // oi0
    public final void p(boolean z, boolean z2) {
        fa3 fa3Var = new fa3();
        this.R0 = fa3Var;
        e17 e17Var = this.e1;
        Handler handler = (Handler) e17Var.b;
        byte b = 1;
        if (handler != null) {
            handler.post(new h50(e17Var, fa3Var, b));
        }
        df9 df9Var = this.d;
        df9Var.getClass();
        boolean z3 = df9Var.b;
        v50 v50Var = this.f1;
        if (z3) {
            db3 db3Var = (db3) v50Var;
            a7i.q(db3Var.S);
            if (!db3Var.Y) {
                db3Var.Y = true;
                db3Var.v();
            }
        } else {
            db3 db3Var2 = (db3) v50Var;
            if (db3Var2.Y) {
                db3Var2.Y = false;
                db3Var2.v();
            }
        }
        sl8 sl8Var = this.f;
        sl8Var.getClass();
        db3 db3Var3 = (db3) v50Var;
        db3Var3.m = sl8Var;
        xjb xjbVar = this.h;
        xjbVar.getClass();
        ((k60) db3Var3.r).f = xjbVar;
        db3Var3.n = new lh3(this, (byte) 22);
    }

    @Override // mq6
    public final long q() {
        if (this.n == 2) {
            M0();
        }
        return this.n1;
    }

    @Override // vq6, oi0
    public final void r(long j, boolean z, boolean z2) {
        super.r(j, z, z2);
        ((db3) this.f1).f();
        this.n1 = j;
        this.u1 = -9223372036854775807L;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
        this.q1 = false;
        this.r1 = false;
        this.o1 = true;
    }

    @Override // vq6
    public final boolean r0(long j, long j2, oq6 oq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, qq4 qq4Var) {
        pq6 pq6Var;
        int i4;
        int i5;
        byteBuffer.getClass();
        this.u1 = -9223372036854775807L;
        if (this.m1 != null && (i2 & 2) != 0) {
            oq6Var.getClass();
            oq6Var.c(i);
            return true;
        }
        if (z) {
            if (oq6Var != null) {
                oq6Var.c(i);
            }
            this.R0.f += i3;
            ((db3) this.f1).G = true;
            return true;
        }
        try {
            try {
                pq6Var = this;
                try {
                    zg zgVar = new zg(pq6Var, byteBuffer, j3, i3);
                    if (oq6Var != null) {
                        oq6Var.i(zgVar);
                    } else {
                        zgVar.run();
                    }
                    if (!pq6Var.h1.get()) {
                        pq6Var.u1 = j3;
                        return false;
                    }
                    if (oq6Var != null) {
                        oq6Var.c(i);
                    }
                    pq6Var.R0.e += i3;
                    return true;
                } catch (r50 e) {
                    e = e;
                    r50 r50Var = e;
                    qq4 qq4Var2 = pq6Var.l1;
                    if (pq6Var.A0) {
                        df9 df9Var = pq6Var.d;
                        df9Var.getClass();
                        if (df9Var.a != 0) {
                            i5 = 5004;
                            throw pq6Var.e(r50Var, qq4Var2, r50Var.a, i5);
                        }
                    }
                    i5 = 5001;
                    throw pq6Var.e(r50Var, qq4Var2, r50Var.a, i5);
                } catch (u50 e2) {
                    e = e2;
                    u50 u50Var = e;
                    if (pq6Var.A0) {
                        df9 df9Var2 = pq6Var.d;
                        df9Var2.getClass();
                        if (df9Var2.a != 0) {
                            i4 = 5003;
                            throw pq6Var.e(u50Var, qq4Var, u50Var.b, i4);
                        }
                    }
                    i4 = 5002;
                    throw pq6Var.e(u50Var, qq4Var, u50Var.b, i4);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                qba.p(e4);
                return false;
            }
        } catch (r50 e5) {
            e = e5;
            pq6Var = this;
        } catch (u50 e6) {
            e = e6;
            pq6Var = this;
        }
    }

    @Override // mq6
    public final boolean s() {
        boolean z = this.q1;
        this.q1 = false;
        return z;
    }

    @Override // oi0
    public final void t() {
        hm6 hm6Var;
        ((k60) ((db3) this.f1).r).d();
        if (Build.VERSION.SDK_INT < 35 || (hm6Var = this.g1) == null) {
            return;
        }
        hm6Var.b();
    }

    @Override // vq6
    public final void u0() {
        try {
            ((db3) this.f1).t();
            long j = this.S0.h;
            if (j != -9223372036854775807L) {
                this.u1 = j;
            }
        } catch (u50 e) {
            throw e(e, e.c, e.b, this.A0 ? 5003 : 5002);
        }
    }

    @Override // oi0
    public final void v() {
        v50 v50Var = this.f1;
        this.q1 = false;
        this.r1 = false;
        this.u1 = -9223372036854775807L;
        try {
            try {
                this.A0 = false;
                v0();
                t0();
            } finally {
                os2.D(this.a0, null);
                this.a0 = null;
            }
        } finally {
            if (this.p1) {
                this.p1 = false;
                ((db3) v50Var).w();
            }
        }
    }

    @Override // oi0
    public final void w() {
        ((db3) this.f1).r();
        this.t1 = true;
    }

    @Override // oi0
    public final void x() {
        M0();
        this.t1 = false;
        ((db3) this.f1).q();
        this.r1 = false;
        this.v1 = -9223372036854775807L;
        this.w1 = false;
    }

    @Override // oi0
    public final mq6 h() {
        return this;
    }
}
