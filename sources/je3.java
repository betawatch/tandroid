// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class je3 {
    public static final ig9 q;
    public final tzb a;
    public final rzb b;
    public final fg0 c;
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
    public final ct5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        ws5 ws5Var = ys5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        i3f.a(6, objArr);
        q = ys5.o(6, objArr);
    }

    public je3(fg0 fg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new tzb();
        this.b = new rzb();
        this.c = fg0Var;
        this.d = dkc.T(i);
        this.e = dkc.T(i2);
        this.f = dkc.T(i3);
        this.g = dkc.T(i4);
        this.h = dkc.T(i5);
        this.i = dkc.T(i6);
        this.j = dkc.T(i7);
        this.k = dkc.T(i8);
        this.l = z;
        this.m = dkc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = ct5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        u4f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(cn8 cn8Var) {
        int i;
        ie3 ie3Var = (ie3) this.o.get(cn8Var);
        ie3Var.getClass();
        synchronized (ie3Var) {
            i = ie3Var.d;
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
    public final boolean c(ve6 ve6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        cn8 cn8Var = ve6Var.a;
        ie3 ie3Var = (ie3) this.o.get(cn8Var);
        ie3Var.getClass();
        int b = b(cn8Var);
        ie3 ie3Var2 = (ie3) this.o.get(cn8Var);
        ie3Var2.getClass();
        boolean z4 = b >= ie3Var2.c;
        if (cn8Var.equals(cn8.c)) {
            return !z4;
        }
        uzb uzbVar = ve6Var.b;
        ox6 ox6Var = uzbVar.m(uzbVar.g(ve6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (ox6Var != null) {
            String scheme = ox6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ve6Var.e;
                if (f > 1.0f) {
                    j = Math.min(dkc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ve6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        fg0 fg0Var = this.c;
                        synchronized (fg0Var) {
                            i = fg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ie3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                vnd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ie3Var.b && ve6Var.d < 500000) {
                                vnd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ie3Var.b = z3;
                        if (!z3) {
                            vnd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ie3Var.b) {
                            vnd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ie3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ie3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ie3Var.b = false;
                }
                return ie3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ve6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ve6Var.d;
        if (j3 >= max) {
        }
        return ie3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        fg0 fg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (fg0Var) {
                fg0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ie3) it.next()).c;
            }
            fg0Var.C(i);
        }
    }
}
