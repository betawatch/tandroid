// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k94 extends j94 {
    public final d57 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public k94(d57 d57Var, int i, ui2 ui2Var, vy vyVar, LogSessionId logSessionId, int i2) {
        super(2, ui2Var, vyVar);
        this.Z = d57Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // j94
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        vc3 vc3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = vc3Var.g(false) ? vc3Var.a : null;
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
    @Override // j94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(et4 et4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = xn2.h(et4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        d57 d57Var = this.Z;
        e43 e43Var = (e43) d57Var.b;
        if (xn2.h(et4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    xn2 xn2Var = et4Var.L;
                    xn2Var.getClass();
                    int i2 = xn2Var.c;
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
                throw e43.c(et4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw e43.c(et4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && et4Var.A >= 7680 && et4Var.B >= 4320 && (str = et4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw e43.c(et4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            dt4 a2 = et4Var.a();
            a2.a(-1.0f);
            et4Var = new et4(a2);
        }
        MediaFormat d = pe.d(et4Var);
        Context context = e43Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = mm2.c(et4Var);
        if (c != null) {
            pe.s(d, "profile", ((Integer) c.first).intValue());
            pe.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (et4Var.A * et4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (aug.a(str4, "vivo 1906") || aug.a(str4, "redmi 7a") || aug.a(str4, "redmi 8")) {
                z = true;
                vc3 a3 = e43Var.a(d, et4Var, a, z, logSessionId);
                d57Var.d = a3.c();
                this.P = a3;
                this.e0 = a3.f;
            }
        }
        z = false;
        vc3 a32 = e43Var.a(d, et4Var, a, z, logSessionId);
        d57Var.d = a32.c();
        this.P = a32;
        this.e0 = a32.f;
    }

    @Override // j94
    public final void N(xb3 xb3Var) {
        long j = this.L;
        y2a y2aVar = this.r;
        y2aVar.getClass();
        boolean z = ((y2aVar.a() & 1) == 0 || j == -9223372036854775807L || xb3Var.e - this.w < j) ? false : true;
        long j2 = xb3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // j94
    public final et4 P(et4 et4Var) {
        if (this.a0 != 3 || !xn2.h(et4Var.L)) {
            return et4Var;
        }
        dt4 a = et4Var.a();
        a.K = xn2.h;
        return new et4(a);
    }

    @Override // j94
    public final et4 Q(et4 et4Var) {
        xn2 xn2Var = et4Var.L;
        if (xn2Var == null || !xn2Var.f()) {
            xn2Var = xn2.h;
        }
        if (this.a0 == 1 && xn2.h(xn2Var)) {
            xn2Var = xn2.h;
        }
        dt4 a = et4Var.a();
        a.K = xn2Var;
        return new et4(a);
    }

    @Override // j94
    public final boolean T(xb3 xb3Var) {
        if (!xb3Var.isEndOfStream()) {
            xb3Var.c.getClass();
            if (this.P == null) {
                xb3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override // ui0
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

    @Override // ui0
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // j94
    public final void O(et4 et4Var) {
    }
}
