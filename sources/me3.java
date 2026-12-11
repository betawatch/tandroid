// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class me3 {
    public static final dh9 q;
    public final i0c a;
    public final g0c b;
    public final kg0 c;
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
    public final fu5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        zt5 zt5Var = bu5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        v3f.a(6, objArr);
        q = bu5.o(6, objArr);
    }

    public me3(kg0 kg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new i0c();
        this.b = new g0c();
        this.c = kg0Var;
        this.d = nkc.T(i);
        this.e = nkc.T(i2);
        this.f = nkc.T(i3);
        this.g = nkc.T(i4);
        this.h = nkc.T(i5);
        this.i = nkc.T(i6);
        this.j = nkc.T(i7);
        this.k = nkc.T(i8);
        this.l = z;
        this.m = nkc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = fu5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        g5f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(zn8 zn8Var) {
        int i;
        le3 le3Var = (le3) this.o.get(zn8Var);
        le3Var.getClass();
        synchronized (le3Var) {
            i = le3Var.d;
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
    public final boolean c(zf6 zf6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        zn8 zn8Var = zf6Var.a;
        le3 le3Var = (le3) this.o.get(zn8Var);
        le3Var.getClass();
        int b = b(zn8Var);
        le3 le3Var2 = (le3) this.o.get(zn8Var);
        le3Var2.getClass();
        boolean z4 = b >= le3Var2.c;
        if (zn8Var.equals(zn8.c)) {
            return !z4;
        }
        j0c j0cVar = zf6Var.b;
        hy6 hy6Var = j0cVar.m(j0cVar.g(zf6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (hy6Var != null) {
            String scheme = hy6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = zf6Var.e;
                if (f > 1.0f) {
                    j = Math.min(nkc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = zf6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        kg0 kg0Var = this.c;
                        synchronized (kg0Var) {
                            i = kg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            le3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                hod.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!le3Var.b && zf6Var.d < 500000) {
                                hod.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        le3Var.b = z3;
                        if (!z3) {
                            hod.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!le3Var.b) {
                            hod.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    le3Var.b = z3;
                    if (!z3) {
                    }
                    if (!le3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    le3Var.b = false;
                }
                return le3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = zf6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = zf6Var.d;
        if (j3 >= max) {
        }
        return le3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        kg0 kg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (kg0Var) {
                kg0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((le3) it.next()).c;
            }
            kg0Var.C(i);
        }
    }
}
