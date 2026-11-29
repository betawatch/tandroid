// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class md3 {
    public static final bc9 q;
    public final bvb a;
    public final zub b;
    public final cg0 c;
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
    public final oq5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        iq5 iq5Var = kq5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        bye.a(6, objArr);
        q = kq5.o(6, objArr);
    }

    public md3(cg0 cg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new bvb();
        this.b = new zub();
        this.c = cg0Var;
        this.d = ifc.T(i);
        this.e = ifc.T(i2);
        this.f = ifc.T(i3);
        this.g = ifc.T(i4);
        this.h = ifc.T(i5);
        this.i = ifc.T(i6);
        this.j = ifc.T(i7);
        this.k = ifc.T(i8);
        this.l = z;
        this.m = ifc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = oq5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        kze.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ti8 ti8Var) {
        int i;
        ld3 ld3Var = (ld3) this.o.get(ti8Var);
        ld3Var.getClass();
        synchronized (ld3Var) {
            i = ld3Var.d;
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
    public final boolean c(ec6 ec6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ti8 ti8Var = ec6Var.a;
        ld3 ld3Var = (ld3) this.o.get(ti8Var);
        ld3Var.getClass();
        int b = b(ti8Var);
        ld3 ld3Var2 = (ld3) this.o.get(ti8Var);
        ld3Var2.getClass();
        boolean z4 = b >= ld3Var2.c;
        if (ti8Var.equals(ti8.c)) {
            return !z4;
        }
        cvb cvbVar = ec6Var.b;
        yu6 yu6Var = cvbVar.m(cvbVar.g(ec6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (yu6Var != null) {
            String scheme = yu6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ec6Var.e;
                if (f > 1.0f) {
                    j = Math.min(ifc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ec6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        cg0 cg0Var = this.c;
                        synchronized (cg0Var) {
                            i = cg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ld3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                rid.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ld3Var.b && ec6Var.d < 500000) {
                                rid.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ld3Var.b = z3;
                        if (!z3) {
                            rid.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ld3Var.b) {
                            rid.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ld3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ld3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ld3Var.b = false;
                }
                return ld3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ec6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ec6Var.d;
        if (j3 >= max) {
        }
        return ld3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        cg0 cg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (cg0Var) {
                cg0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ld3) it.next()).c;
            }
            cg0Var.C(i);
        }
    }
}
