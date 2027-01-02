// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r54 extends q54 {
    public final yy6 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public r54(yy6 yy6Var, int i, mg2 mg2Var, qy qyVar, LogSessionId logSessionId, int i2) {
        super(2, mg2Var, qyVar);
        this.Z = yy6Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override // q54
    public final boolean L() {
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        ba3 ba3Var = this.P;
        MediaCodec.BufferInfo bufferInfo = ba3Var.g(false) ? ba3Var.a : null;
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
    @Override // q54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M(wo4 wo4Var) {
        boolean z;
        String str;
        this.O.getClass();
        boolean z2 = nl2.h(wo4Var.L) && this.a0 == 1;
        Surface a = this.O.a();
        a.getClass();
        LogSessionId logSessionId = this.d0;
        yy6 yy6Var = this.Z;
        m13 m13Var = (m13) yy6Var.b;
        if (nl2.h(wo4Var.L)) {
            if (z2) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    nl2 nl2Var = wo4Var.L;
                    nl2Var.getClass();
                    int i2 = nl2Var.c;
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
                throw m13.c(wo4Var, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw m13.c(wo4Var, "Decoding HDR is not supported on this device.");
            }
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 31 && wo4Var.A >= 7680 && wo4Var.B >= 4320 && (str = wo4Var.t) != null && str.equals("video/hevc")) {
            String str3 = Build.MODEL;
            if (str3.equals("SM-F711U1") || str3.equals("SM-F926U1")) {
                throw m13.c(wo4Var, "Decoding 8k is not supported on this device.");
            }
        }
        if (i3 < 30 && Build.DEVICE.equals("joyeuse")) {
            vo4 a2 = wo4Var.a();
            a2.a(-1.0f);
            wo4Var = new wo4(a2);
        }
        MediaFormat d = re.d(wo4Var);
        Context context = m13Var.a;
        if (i3 >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            d.setInteger("allow-frame-drop", 0);
        }
        if (i3 >= 31 && z2) {
            d.setInteger("color-transfer-request", 3);
        }
        Pair c = dk2.c(wo4Var);
        if (c != null) {
            re.s(d, "profile", ((Integer) c.first).intValue());
            re.s(d, "level", ((Integer) c.second).intValue());
        }
        if (i3 >= 35) {
            d.setInteger("importance", 2000);
        }
        if (wo4Var.A * wo4Var.B >= 2073600) {
            String str4 = Build.MODEL;
            if (k1h.a(str4, "vivo 1906") || k1h.a(str4, "redmi 7a") || k1h.a(str4, "redmi 8")) {
                z = true;
                ba3 a3 = m13Var.a(d, wo4Var, a, z, logSessionId);
                yy6Var.d = a3.c();
                this.P = a3;
                this.e0 = a3.f;
            }
        }
        z = false;
        ba3 a32 = m13Var.a(d, wo4Var, a, z, logSessionId);
        yy6Var.d = a32.c();
        this.P = a32;
        this.e0 = a32.f;
    }

    @Override // q54
    public final void N(d93 d93Var) {
        long j = this.L;
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        boolean z = ((ss9Var.a() & 1) == 0 || j == -9223372036854775807L || d93Var.e - this.w < j) ? false : true;
        long j2 = d93Var.e;
        if (j2 < this.x || z) {
            this.b0.add(Long.valueOf(j2));
        }
    }

    @Override // q54
    public final wo4 P(wo4 wo4Var) {
        if (this.a0 != 3 || !nl2.h(wo4Var.L)) {
            return wo4Var;
        }
        vo4 a = wo4Var.a();
        a.K = nl2.h;
        return new wo4(a);
    }

    @Override // q54
    public final wo4 Q(wo4 wo4Var) {
        nl2 nl2Var = wo4Var.L;
        if (nl2Var == null || !nl2Var.f()) {
            nl2Var = nl2.h;
        }
        if (this.a0 == 1 && nl2.h(nl2Var)) {
            nl2Var = nl2.h;
        }
        vo4 a = wo4Var.a();
        a.K = nl2Var;
        return new wo4(a);
    }

    @Override // q54
    public final boolean T(d93 d93Var) {
        if (!d93Var.isEndOfStream()) {
            d93Var.c.getClass();
            if (this.P == null) {
                d93Var.e -= this.N;
            }
        }
        return false;
    }

    @Override // ni0
    public final long h(long j, long j2) {
        if (this.n == 1) {
            return 1000000L;
        }
        int i = this.e0;
        if (i == -1) {
            return 10000L;
        }
        return i * 2000;
    }

    @Override // ni0
    public final String j() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override // q54
    public final void O(wo4 wo4Var) {
    }
}
