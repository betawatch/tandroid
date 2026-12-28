// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j94 extends i94 {
    public final w37 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public j94(w37 w37Var, int i, ti2 ti2Var, vy vyVar, LogSessionId logSessionId, int i2) {
        super(2, ti2Var, vyVar);
        this.Z = w37Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // i94
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        uc3 uc3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = uc3Var.g(false) ? uc3Var.a : null;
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
    @Override // i94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(dt4 dt4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = wn2.h(dt4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        w37 w37Var = this.Z;
        d43 d43Var = (d43) w37Var.b;
        if (wn2.h(dt4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    wn2 wn2Var = dt4Var.L;
                    wn2Var.getClass();
                    int i2 = wn2Var.c;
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
                throw d43.c(dt4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw d43.c(dt4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && dt4Var.A >= 7680 && dt4Var.B >= 4320 && (str = dt4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw d43.c(dt4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            ct4 a2 = dt4Var.a();
            a2.a(-1.0f);
            dt4Var = new dt4(a2);
        }
        MediaFormat d = pe.d(dt4Var);
        Context context = d43Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = lm2.c(dt4Var);
        if (c != null) {
            pe.s(d, "profile", ((Integer) c.first).intValue());
            pe.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (dt4Var.A * dt4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (iqg.a(str4, "vivo 1906") || iqg.a(str4, "redmi 7a") || iqg.a(str4, "redmi 8")) {
                z = true;
                uc3 a3 = d43Var.a(d, dt4Var, a, z, logSessionId);
                w37Var.d = a3.c();
                this.P = a3;
                this.e0 = a3.f;
            }
        }
        z = false;
        uc3 a32 = d43Var.a(d, dt4Var, a, z, logSessionId);
        w37Var.d = a32.c();
        this.P = a32;
        this.e0 = a32.f;
    }

    @Override // i94
    public final void N(wb3 wb3Var) {
        long j = this.L;
        f1a f1aVar = this.r;
        f1aVar.getClass();
        boolean z = ((f1aVar.a() & 1) == 0 || j == -9223372036854775807L || wb3Var.e - this.w < j) ? false : true;
        long j2 = wb3Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // i94
    public final dt4 P(dt4 dt4Var) {
        if (this.a0 != 3 || !wn2.h(dt4Var.L)) {
            return dt4Var;
        }
        ct4 a = dt4Var.a();
        a.K = wn2.h;
        return new dt4(a);
    }

    @Override // i94
    public final dt4 Q(dt4 dt4Var) {
        wn2 wn2Var = dt4Var.L;
        if (wn2Var == null || !wn2Var.f()) {
            wn2Var = wn2.h;
        }
        if (this.a0 == 1 && wn2.h(wn2Var)) {
            wn2Var = wn2.h;
        }
        ct4 a = dt4Var.a();
        a.K = wn2Var;
        return new dt4(a);
    }

    @Override // i94
    public final boolean T(wb3 wb3Var) {
        if (!wb3Var.isEndOfStream()) {
            wb3Var.c.getClass();
            if (this.P == null) {
                wb3Var.e -= this.N;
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

    @Override // i94
    public final void O(dt4 dt4Var) {
    }
}
