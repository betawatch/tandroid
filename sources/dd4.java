// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dd4 extends cd4 {
    public final ma7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public dd4(ma7 ma7Var, int i, nl2 nl2Var, mz mzVar, LogSessionId logSessionId, int i2) {
        super(2, nl2Var, mzVar);
        this.Z = ma7Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // cd4
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        xf3 xf3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = xf3Var.g(false) ? xf3Var.a : null;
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
    @Override // cd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(gx4 gx4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = rq2.h(gx4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        ma7 ma7Var = this.Z;
        h73 h73Var = (h73) ma7Var.b;
        if (rq2.h(gx4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    rq2 rq2Var = gx4Var.L;
                    rq2Var.getClass();
                    int i2 = rq2Var.c;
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
                throw h73.d(gx4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw h73.d(gx4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && gx4Var.A >= 7680 && gx4Var.B >= 4320 && (str = gx4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw h73.d(gx4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            fx4 a2 = gx4Var.a();
            a2.a(-1.0f);
            gx4Var = new gx4(a2);
        }
        MediaFormat d = ue.d(gx4Var);
        Context context = h73Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = gp2.c(gx4Var);
        if (c != null) {
            ue.s(d, "profile", ((Integer) c.first).intValue());
            ue.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (gx4Var.A * gx4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (ife.a(str4, "vivo 1906") || ife.a(str4, "redmi 7a") || ife.a(str4, "redmi 8")) {
                z = true;
                xf3 b = h73Var.b(d, gx4Var, a, z, logSessionId);
                ma7Var.d = b.c();
                this.P = b;
                this.e0 = b.f;
            }
        }
        z = false;
        xf3 b2 = h73Var.b(d, gx4Var, a, z, logSessionId);
        ma7Var.d = b2.c();
        this.P = b2;
        this.e0 = b2.f;
    }

    @Override // cd4
    public final void N(ze3 ze3Var) {
        long j = this.L;
        caa caaVar = this.r;
        caaVar.getClass();
        boolean z = ((caaVar.a() & 1) == 0 || j == -9223372036854775807L || ze3Var.e - this.w < j) ? false : true;
        long j2 = ze3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // cd4
    public final gx4 P(gx4 gx4Var) {
        if (this.a0 != 3 || !rq2.h(gx4Var.L)) {
            return gx4Var;
        }
        fx4 a = gx4Var.a();
        a.K = rq2.h;
        return new gx4(a);
    }

    @Override // cd4
    public final gx4 Q(gx4 gx4Var) {
        rq2 rq2Var = gx4Var.L;
        if (rq2Var == null || !rq2Var.f()) {
            rq2Var = rq2.h;
        }
        if (this.a0 == 1 && rq2.h(rq2Var)) {
            rq2Var = rq2.h;
        }
        fx4 a = gx4Var.a();
        a.K = rq2Var;
        return new gx4(a);
    }

    @Override // cd4
    public final boolean T(ze3 ze3Var) {
        if (!ze3Var.isEndOfStream()) {
            ze3Var.c.getClass();
            if (this.P == null) {
                ze3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override // qj0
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

    @Override // qj0
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // cd4
    public final void O(gx4 gx4Var) {
    }
}
