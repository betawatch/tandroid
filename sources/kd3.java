// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class kd3 {
    public static final de9 q;
    public final dxb a;
    public final bxb b;
    public final mf0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final boolean l;
    public final long m;
    public final sr5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        mr5 mr5Var = or5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        o0f.a(6, objArr);
        q = or5.o(6, objArr);
    }

    public kd3(mf0 mf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
        a(i5, 0, "bufferForPlaybackMs", "0");
        a(i6, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        a(i7, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i8, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        a(i, i5, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i6, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        a(i, i7, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i8, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a(i3, i, "maxBufferMs", "minBufferMs");
        a(i4, i2, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = new dxb();
        this.b = new bxb();
        this.c = mf0Var;
        this.d = mhc.T(i);
        this.e = mhc.T(i2);
        this.f = mhc.T(i3);
        this.g = mhc.T(i4);
        this.h = mhc.T(i5);
        this.i = mhc.T(i6);
        this.j = mhc.T(i7);
        this.k = mhc.T(i8);
        this.l = z;
        this.m = mhc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = sr5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        y1f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(yk8 yk8Var) {
        int i;
        jd3 jd3Var = (jd3) this.o.get(yk8Var);
        jd3Var.getClass();
        synchronized (jd3Var) {
            i = jd3Var.d;
        }
        return i << 16;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(kd6 kd6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        yk8 yk8Var = kd6Var.a;
        jd3 jd3Var = (jd3) this.o.get(yk8Var);
        jd3Var.getClass();
        int b = b(yk8Var);
        jd3 jd3Var2 = (jd3) this.o.get(yk8Var);
        jd3Var2.getClass();
        boolean z4 = b >= jd3Var2.c;
        if (yk8Var.equals(yk8.c)) {
            return !z4;
        }
        exb exbVar = kd6Var.b;
        dw6 dw6Var = exbVar.m(exbVar.g(kd6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (dw6Var != null) {
            String scheme = dw6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = kd6Var.e;
                if (f > 1.0f) {
                    j = Math.min(mhc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = kd6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        mf0 mf0Var = this.c;
                        synchronized (mf0Var) {
                            i = mf0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            jd3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                bld.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!jd3Var.b && kd6Var.d < 500000) {
                                bld.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        jd3Var.b = z3;
                        if (!z3) {
                            bld.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!jd3Var.b) {
                            bld.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    jd3Var.b = z3;
                    if (!z3) {
                    }
                    if (!jd3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    jd3Var.b = false;
                }
                return jd3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = kd6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = kd6Var.d;
        if (j3 >= max) {
        }
        return jd3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        mf0 mf0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (mf0Var) {
                mf0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((jd3) it.next()).c;
            }
            mf0Var.C(i);
        }
    }
}
