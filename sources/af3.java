// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class af3 {
    public static final li9 q;
    public final k2c a;
    public final i2c b;
    public final lg0 c;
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
    public final fv5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        zu5 zu5Var = bv5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        f6f.a(6, objArr);
        q = bv5.o(6, objArr);
    }

    public af3(lg0 lg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new k2c();
        this.b = new i2c();
        this.c = lg0Var;
        this.d = smc.T(i);
        this.e = smc.T(i2);
        this.f = smc.T(i3);
        this.g = smc.T(i4);
        this.h = smc.T(i5);
        this.i = smc.T(i6);
        this.j = smc.T(i7);
        this.k = smc.T(i8);
        this.l = z;
        this.m = smc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = fv5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        o7f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(fp8 fp8Var) {
        int i;
        ze3 ze3Var = (ze3) this.o.get(fp8Var);
        ze3Var.getClass();
        synchronized (ze3Var) {
            i = ze3Var.d;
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
    public final boolean c(ah6 ah6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        fp8 fp8Var = ah6Var.a;
        ze3 ze3Var = (ze3) this.o.get(fp8Var);
        ze3Var.getClass();
        int b = b(fp8Var);
        ze3 ze3Var2 = (ze3) this.o.get(fp8Var);
        ze3Var2.getClass();
        boolean z4 = b >= ze3Var2.c;
        if (fp8Var.equals(fp8.c)) {
            return !z4;
        }
        l2c l2cVar = ah6Var.b;
        iz6 iz6Var = l2cVar.m(l2cVar.g(ah6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (iz6Var != null) {
            String scheme = iz6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ah6Var.e;
                if (f > 1.0f) {
                    j = Math.min(smc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ah6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        lg0 lg0Var = this.c;
                        synchronized (lg0Var) {
                            i = lg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ze3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                nqd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ze3Var.b && ah6Var.d < 500000) {
                                nqd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ze3Var.b = z3;
                        if (!z3) {
                            nqd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ze3Var.b) {
                            nqd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ze3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ze3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ze3Var.b = false;
                }
                return ze3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ah6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ah6Var.d;
        if (j3 >= max) {
        }
        return ze3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        lg0 lg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (lg0Var) {
                lg0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ze3) it.next()).c;
            }
            lg0Var.C(i);
        }
    }
}
