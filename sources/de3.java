// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class de3 {
    public static final yf9 q;
    public final mzb a;
    public final kzb b;
    public final ag0 c;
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
    public final vs5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        ps5 ps5Var = rs5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        e3f.a(6, objArr);
        q = rs5.o(6, objArr);
    }

    public de3(ag0 ag0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new mzb();
        this.b = new kzb();
        this.c = ag0Var;
        this.d = wjc.T(i);
        this.e = wjc.T(i2);
        this.f = wjc.T(i3);
        this.g = wjc.T(i4);
        this.h = wjc.T(i5);
        this.i = wjc.T(i6);
        this.j = wjc.T(i7);
        this.k = wjc.T(i8);
        this.l = z;
        this.m = wjc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = vs5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        q4f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(vm8 vm8Var) {
        int i;
        ce3 ce3Var = (ce3) this.o.get(vm8Var);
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
    public final boolean c(qe6 qe6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        vm8 vm8Var = qe6Var.a;
        ce3 ce3Var = (ce3) this.o.get(vm8Var);
        ce3Var.getClass();
        int b = b(vm8Var);
        ce3 ce3Var2 = (ce3) this.o.get(vm8Var);
        ce3Var2.getClass();
        boolean z4 = b >= ce3Var2.c;
        if (vm8Var.equals(vm8.c)) {
            return !z4;
        }
        nzb nzbVar = qe6Var.b;
        ix6 ix6Var = nzbVar.m(nzbVar.g(qe6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (ix6Var != null) {
            String scheme = ix6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = qe6Var.e;
                if (f > 1.0f) {
                    j = Math.min(wjc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = qe6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        ag0 ag0Var = this.c;
                        synchronized (ag0Var) {
                            i = ag0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ce3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                qnd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ce3Var.b && qe6Var.d < 500000) {
                                qnd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ce3Var.b = z3;
                        if (!z3) {
                            qnd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ce3Var.b) {
                            qnd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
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
        f = qe6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = qe6Var.d;
        if (j3 >= max) {
        }
        return ce3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        ag0 ag0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (ag0Var) {
                ag0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ce3) it.next()).c;
            }
            ag0Var.C(i);
        }
    }
}
