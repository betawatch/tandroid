// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kd3 {
    public static final ce9 q;
    public final bxb a;
    public final zwb b;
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
    public final tr5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        nr5 nr5Var = pr5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        n0f.a(6, objArr);
        q = pr5.o(6, objArr);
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
        this.a = new bxb();
        this.b = new zwb();
        this.c = mf0Var;
        this.d = jhc.T(i);
        this.e = jhc.T(i2);
        this.f = jhc.T(i3);
        this.g = jhc.T(i4);
        this.h = jhc.T(i5);
        this.i = jhc.T(i6);
        this.j = jhc.T(i7);
        this.k = jhc.T(i8);
        this.l = z;
        this.m = jhc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = tr5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        x1f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(wk8 wk8Var) {
        int i;
        jd3 jd3Var = (jd3) this.o.get(wk8Var);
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
    public final boolean c(ld6 ld6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        wk8 wk8Var = ld6Var.a;
        jd3 jd3Var = (jd3) this.o.get(wk8Var);
        jd3Var.getClass();
        int b = b(wk8Var);
        jd3 jd3Var2 = (jd3) this.o.get(wk8Var);
        jd3Var2.getClass();
        boolean z4 = b >= jd3Var2.c;
        if (wk8Var.equals(wk8.c)) {
            return !z4;
        }
        cxb cxbVar = ld6Var.b;
        ew6 ew6Var = cxbVar.m(cxbVar.g(ld6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (ew6Var != null) {
            String scheme = ew6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ld6Var.e;
                if (f > 1.0f) {
                    j = Math.min(jhc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ld6Var.d;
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
                                ald.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!jd3Var.b && ld6Var.d < 500000) {
                                ald.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        jd3Var.b = z3;
                        if (!z3) {
                            ald.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!jd3Var.b) {
                            ald.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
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
        f = ld6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ld6Var.d;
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
