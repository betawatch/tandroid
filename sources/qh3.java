// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qh3 {
    public static final tq9 r;
    public final zvd a;
    public final xvd b;
    public final uh0 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final int l;
    public final boolean m;
    public final long n;
    public final x06 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        vv4 vv4Var = t06.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        u2h.a(6, objArr);
        r = t06.o(6, objArr);
    }

    public qh3(uh0 uh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new zvd();
        this.b = new xvd();
        this.c = uh0Var;
        this.d = ghe.X(i);
        this.e = ghe.X(i2);
        this.f = ghe.X(i3);
        this.g = ghe.X(i4);
        this.h = ghe.X(i5);
        this.i = ghe.X(i6);
        this.j = ghe.X(i7);
        this.k = ghe.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ghe.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = x06.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        i4h.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ex8 ex8Var) {
        int i;
        ph3 ph3Var = (ph3) this.p.get(ex8Var);
        ph3Var.getClass();
        synchronized (ph3Var) {
            i = ph3Var.d;
        }
        this.c.getClass();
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
    public final boolean c(gn6 gn6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ex8 ex8Var = gn6Var.a;
        ph3 ph3Var = (ph3) this.p.get(ex8Var);
        ph3Var.getClass();
        int b = b(ex8Var);
        ph3 ph3Var2 = (ph3) this.p.get(ex8Var);
        ph3Var2.getClass();
        boolean z4 = b >= ph3Var2.c;
        if (ex8Var.equals(ex8.c)) {
            return !z4;
        }
        awd awdVar = gn6Var.b;
        g67 g67Var = awdVar.m(awdVar.g(gn6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (g67Var != null) {
            String scheme = g67Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = gn6Var.e;
                if (f > 1.0f) {
                    j = Math.min(ghe.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = gn6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.m : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        uh0 uh0Var = this.c;
                        synchronized (uh0Var) {
                            i = uh0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ph3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                rmf.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ph3Var.b && gn6Var.d < 500000) {
                                rmf.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ph3Var.b = z3;
                        if (!z3) {
                            rmf.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ph3Var.b) {
                            rmf.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ph3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ph3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ph3Var.b = false;
                }
                return ph3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = gn6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = gn6Var.d;
        if (j3 >= max) {
        }
        return ph3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        uh0 uh0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (uh0Var) {
                uh0Var.C(0);
            }
        } else {
            Iterator it = this.p.values().iterator();
            while (it.hasNext()) {
                i += ((ph3) it.next()).c;
            }
            uh0Var.C(i);
        }
    }
}
