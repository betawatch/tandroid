// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class de3 {
    public static final se9 q;
    public final vxb a;
    public final txb b;
    public final zf0 c;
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
    public final ms5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        gs5 gs5Var = is5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        l1f.a(6, objArr);
        q = is5.o(6, objArr);
    }

    public de3(zf0 zf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new vxb();
        this.b = new txb();
        this.c = zf0Var;
        this.d = gic.T(i);
        this.e = gic.T(i2);
        this.f = gic.T(i3);
        this.g = gic.T(i4);
        this.h = gic.T(i5);
        this.i = gic.T(i6);
        this.j = gic.T(i7);
        this.k = gic.T(i8);
        this.l = z;
        this.m = gic.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = ms5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        v2f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(nl8 nl8Var) {
        int i;
        ce3 ce3Var = (ce3) this.o.get(nl8Var);
        ce3Var.getClass();
        synchronized (ce3Var) {
            i = ce3Var.d;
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
    public final boolean c(ee6 ee6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        nl8 nl8Var = ee6Var.a;
        ce3 ce3Var = (ce3) this.o.get(nl8Var);
        ce3Var.getClass();
        int b = b(nl8Var);
        ce3 ce3Var2 = (ce3) this.o.get(nl8Var);
        ce3Var2.getClass();
        boolean z4 = b >= ce3Var2.c;
        if (nl8Var.equals(nl8.c)) {
            return !z4;
        }
        wxb wxbVar = ee6Var.b;
        ww6 ww6Var = wxbVar.m(wxbVar.g(ee6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (ww6Var != null) {
            String scheme = ww6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ee6Var.e;
                if (f > 1.0f) {
                    j = Math.min(gic.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ee6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        zf0 zf0Var = this.c;
                        synchronized (zf0Var) {
                            i = zf0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ce3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                amd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ce3Var.b && ee6Var.d < 500000) {
                                amd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ce3Var.b = z3;
                        if (!z3) {
                            amd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ce3Var.b) {
                            amd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ce3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ce3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ce3Var.b = false;
                }
                return ce3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ee6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ee6Var.d;
        if (j3 >= max) {
        }
        return ce3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        zf0 zf0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (zf0Var) {
                zf0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ce3) it.next()).c;
            }
            zf0Var.C(i);
        }
    }
}
