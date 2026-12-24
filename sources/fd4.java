// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class fd4 extends ed4 {
    public final bb7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public fd4(bb7 bb7Var, int i, pl2 pl2Var, mz mzVar, LogSessionId logSessionId, int i2) {
        super(2, pl2Var, mzVar);
        this.Z = bb7Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // ed4
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        zf3 zf3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = zf3Var.g(false) ? zf3Var.a : null;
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
    @Override // ed4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(ix4 ix4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = tq2.h(ix4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        bb7 bb7Var = this.Z;
        j73 j73Var = (j73) bb7Var.b;
        if (tq2.h(ix4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    tq2 tq2Var = ix4Var.L;
                    tq2Var.getClass();
                    int i2 = tq2Var.c;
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
                throw j73.d(ix4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw j73.d(ix4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && ix4Var.A >= 7680 && ix4Var.B >= 4320 && (str = ix4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw j73.d(ix4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            hx4 a2 = ix4Var.a();
            a2.a(-1.0f);
            ix4Var = new ix4(a2);
        }
        MediaFormat d = ue.d(ix4Var);
        Context context = j73Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = ip2.c(ix4Var);
        if (c != null) {
            ue.s(d, "profile", ((Integer) c.first).intValue());
            ue.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (ix4Var.A * ix4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (mge.a(str4, "vivo 1906") || mge.a(str4, "redmi 7a") || mge.a(str4, "redmi 8")) {
                z = true;
                zf3 b = j73Var.b(d, ix4Var, a, z, logSessionId);
                bb7Var.d = b.c();
                this.P = b;
                this.e0 = b.f;
            }
        }
        z = false;
        zf3 b2 = j73Var.b(d, ix4Var, a, z, logSessionId);
        bb7Var.d = b2.c();
        this.P = b2;
        this.e0 = b2.f;
    }

    @Override // ed4
    public final void N(bf3 bf3Var) {
        long j = this.L;
        cba cbaVar = this.r;
        cbaVar.getClass();
        boolean z = ((cbaVar.a() & 1) == 0 || j == -9223372036854775807L || bf3Var.e - this.w < j) ? false : true;
        long j2 = bf3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // ed4
    public final ix4 P(ix4 ix4Var) {
        if (this.a0 != 3 || !tq2.h(ix4Var.L)) {
            return ix4Var;
        }
        hx4 a = ix4Var.a();
        a.K = tq2.h;
        return new ix4(a);
    }

    @Override // ed4
    public final ix4 Q(ix4 ix4Var) {
        tq2 tq2Var = ix4Var.L;
        if (tq2Var == null || !tq2Var.f()) {
            tq2Var = tq2.h;
        }
        if (this.a0 == 1 && tq2.h(tq2Var)) {
            tq2Var = tq2.h;
        }
        hx4 a = ix4Var.a();
        a.K = tq2Var;
        return new ix4(a);
    }

    @Override // ed4
    public final boolean T(bf3 bf3Var) {
        if (!bf3Var.isEndOfStream()) {
            bf3Var.c.getClass();
            if (this.P == null) {
                bf3Var.e -= this.N;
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

    @Override // ed4
    public final void O(ix4 ix4Var) {
    }
}
