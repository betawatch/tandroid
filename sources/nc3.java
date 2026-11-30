// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nc3 {
    public static final rb9 q;
    public final pub a;
    public final nub b;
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
    public final sp5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        mp5 mp5Var = op5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        pxe.a(6, objArr);
        q = op5.o(6, objArr);
    }

    public nc3(cf0 cf0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new pub();
        this.b = new nub();
        this.c = cf0Var;
        this.d = xec.T(i);
        this.e = xec.T(i2);
        this.f = xec.T(i3);
        this.g = xec.T(i4);
        this.h = xec.T(i5);
        this.i = xec.T(i6);
        this.j = xec.T(i7);
        this.k = xec.T(i8);
        this.l = z;
        this.m = xec.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = sp5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        yye.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ki8 ki8Var) {
        int i;
        mc3 mc3Var = (mc3) this.o.get(ki8Var);
        mc3Var.getClass();
        synchronized (mc3Var) {
            i = mc3Var.d;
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
    public final boolean c(jb6 jb6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ki8 ki8Var = jb6Var.a;
        mc3 mc3Var = (mc3) this.o.get(ki8Var);
        mc3Var.getClass();
        int b = b(ki8Var);
        mc3 mc3Var2 = (mc3) this.o.get(ki8Var);
        mc3Var2.getClass();
        boolean z4 = b >= mc3Var2.c;
        if (ki8Var.equals(ki8.c)) {
            return !z4;
        }
        qub qubVar = jb6Var.b;
        eu6 eu6Var = qubVar.m(qubVar.g(jb6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (eu6Var != null) {
            String scheme = eu6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = jb6Var.e;
                if (f > 1.0f) {
                    j = Math.min(xec.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = jb6Var.d;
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
                            mc3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                bid.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!mc3Var.b && jb6Var.d < 500000) {
                                bid.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        mc3Var.b = z3;
                        if (!z3) {
                            bid.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!mc3Var.b) {
                            bid.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    mc3Var.b = z3;
                    if (!z3) {
                    }
                    if (!mc3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    mc3Var.b = false;
                }
                return mc3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = jb6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = jb6Var.d;
        if (j3 >= max) {
        }
        return mc3Var.b;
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
                i += ((mc3) it.next()).c;
            }
            cf0Var.C(i);
        }
    }
}
