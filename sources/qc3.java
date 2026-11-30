// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qc3 {
    public static final yc9 q;
    public final wvb a;
    public final uvb b;
    public final cf0 c;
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
    public final wq5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        qq5 qq5Var = sq5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        jze.a(6, objArr);
        q = sq5.o(6, objArr);
    }

    public qc3(cf0 cf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new wvb();
        this.b = new uvb();
        this.c = cf0Var;
        this.d = egc.T(i);
        this.e = egc.T(i2);
        this.f = egc.T(i3);
        this.g = egc.T(i4);
        this.h = egc.T(i5);
        this.i = egc.T(i6);
        this.j = egc.T(i7);
        this.k = egc.T(i8);
        this.l = z;
        this.m = egc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = wq5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        u0f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(sj8 sj8Var) {
        int i;
        pc3 pc3Var = (pc3) this.o.get(sj8Var);
        pc3Var.getClass();
        synchronized (pc3Var) {
            i = pc3Var.d;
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
    public final boolean c(nc6 nc6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        sj8 sj8Var = nc6Var.a;
        pc3 pc3Var = (pc3) this.o.get(sj8Var);
        pc3Var.getClass();
        int b = b(sj8Var);
        pc3 pc3Var2 = (pc3) this.o.get(sj8Var);
        pc3Var2.getClass();
        boolean z4 = b >= pc3Var2.c;
        if (sj8Var.equals(sj8.c)) {
            return !z4;
        }
        xvb xvbVar = nc6Var.b;
        gv6 gv6Var = xvbVar.m(xvbVar.g(nc6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (gv6Var != null) {
            String scheme = gv6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = nc6Var.e;
                if (f > 1.0f) {
                    j = Math.min(egc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = nc6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        cf0 cf0Var = this.c;
                        synchronized (cf0Var) {
                            i = cf0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            pc3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                xjd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!pc3Var.b && nc6Var.d < 500000) {
                                xjd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        pc3Var.b = z3;
                        if (!z3) {
                            xjd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!pc3Var.b) {
                            xjd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    pc3Var.b = z3;
                    if (!z3) {
                    }
                    if (!pc3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    pc3Var.b = false;
                }
                return pc3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = nc6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = nc6Var.d;
        if (j3 >= max) {
        }
        return pc3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        cf0 cf0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (cf0Var) {
                cf0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((pc3) it.next()).c;
            }
            cf0Var.C(i);
        }
    }
}
