// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j74 extends i74 {
    public final f17 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public j74(f17 f17Var, int i, hh2 hh2Var, ry ryVar, LogSessionId logSessionId, int i2) {
        super(2, hh2Var, ryVar);
        this.Z = f17Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // i74
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        gb3 gb3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = gb3Var.g(false) ? gb3Var.a : null;
        if (bufferInfo != null) {
            long j = bufferInfo.presentationTimeUs;
            long j2 = j - this.N;
            if (j2 >= 0) {
                ArrayList arrayList = this.b0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (((Long) arrayList.get(i)).longValue() == j) {
                        arrayList.remove(i);
                    }
                }
                long j3 = this.f0;
                long j4 = this.c0;
                if (j4 != -9223372036854775807L && j3 != -9223372036854775807L && j2 < j3) {
                    this.P.j();
                    return true;
                }
                if (this.O.d() != this.e0 && this.O.h(j2)) {
                    this.P.k(j2, true);
                    if (j4 != -9223372036854775807L) {
                        long j5 = this.f0;
                        this.f0 = j5 == -9223372036854775807L ? j2 + j4 : j5 + j4;
                    }
                    return true;
                }
            }
            this.P.j();
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (r11.equals("SM-X900") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (android.os.Build.MODEL.startsWith("SM-F936") != false) goto L33;
     */
    @Override // i74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(qq4 qq4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = jm2.h(qq4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        f17 f17Var = this.Z;
        wk0 wk0Var = (wk0) f17Var.b;
        if (jm2.h(qq4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    jm2 jm2Var = qq4Var.L;
                    jm2Var.getClass();
                    int i2 = jm2Var.c;
                    if (!Build.MANUFACTURER.equals("Google") || !Build.ID.startsWith("TP1A")) {
                        if (i2 == 7) {
                            String str2 = Build.MODEL;
                            if (!str2.startsWith("SM-F936")) {
                                if (!str2.startsWith("SM-F916")) {
                                    if (!str2.startsWith("SM-F721")) {
                                    }
                                }
                            }
                        }
                        if (i < 34) {
                            if (i2 == 6) {
                            }
                        }
                    }
                }
                throw wk0.c(qq4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw wk0.c(qq4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && qq4Var.A >= 7680 && qq4Var.B >= 4320 && (str = qq4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw wk0.c(qq4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            pq4 a2 = qq4Var.a();
            a2.a(-1.0f);
            qq4Var = new qq4(a2);
        }
        MediaFormat d = re.d(qq4Var);
        Context context = wk0Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = zk2.c(qq4Var);
        if (c != null) {
            re.s(d, "profile", ((Integer) c.first).intValue());
            re.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (qq4Var.A * qq4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (r1h.a(str4, "vivo 1906") || r1h.a(str4, "redmi 7a") || r1h.a(str4, "redmi 8")) {
                z = true;
                gb3 a3 = wk0Var.a(d, qq4Var, a, z, logSessionId);
                f17Var.d = a3.c();
                this.P = a3;
                this.e0 = a3.f;
            }
        }
        z = false;
        gb3 a32 = wk0Var.a(d, qq4Var, a, z, logSessionId);
        f17Var.d = a32.c();
        this.P = a32;
        this.e0 = a32.f;
    }

    @Override // i74
    public final void N(ia3 ia3Var) {
        long j = this.L;
        ax9 ax9Var = this.r;
        ax9Var.getClass();
        boolean z = ((ax9Var.a() & 1) == 0 || j == -9223372036854775807L || ia3Var.e - this.w < j) ? false : true;
        long j2 = ia3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // i74
    public final qq4 P(qq4 qq4Var) {
        if (this.a0 != 3 || !jm2.h(qq4Var.L)) {
            return qq4Var;
        }
        pq4 a = qq4Var.a();
        a.K = jm2.h;
        return new qq4(a);
    }

    @Override // i74
    public final qq4 Q(qq4 qq4Var) {
        jm2 jm2Var = qq4Var.L;
        if (jm2Var == null || !jm2Var.f()) {
            jm2Var = jm2.h;
        }
        if (this.a0 == 1 && jm2.h(jm2Var)) {
            jm2Var = jm2.h;
        }
        pq4 a = qq4Var.a();
        a.K = jm2Var;
        return new qq4(a);
    }

    @Override // i74
    public final boolean T(ia3 ia3Var) {
        if (!ia3Var.isEndOfStream()) {
            ia3Var.c.getClass();
            if (this.P == null) {
                ia3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override // oi0
    public final long g(long j, long j2) {
        if (this.n == 1) {
            return 1000000L;
        }
        int i = this.e0;
        if (i == -1) {
            return 10000L;
        }
        return i * 2000;
    }

    @Override // oi0
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // i74
    public final void O(qq4 qq4Var) {
    }
}
