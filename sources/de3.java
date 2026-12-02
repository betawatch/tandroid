// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class de3 {
    public static final te9 q;
    public final wxb a;
    public final uxb b;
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
    public final ns5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        hs5 hs5Var = js5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        m1f.a(6, objArr);
        q = js5.o(6, objArr);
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
        this.a = new wxb();
        this.b = new uxb();
        this.c = zf0Var;
        this.d = hic.T(i);
        this.e = hic.T(i2);
        this.f = hic.T(i3);
        this.g = hic.T(i4);
        this.h = hic.T(i5);
        this.i = hic.T(i6);
        this.j = hic.T(i7);
        this.k = hic.T(i8);
        this.l = z;
        this.m = hic.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = ns5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        w2f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ol8 ol8Var) {
        int i;
        ce3 ce3Var = (ce3) this.o.get(ol8Var);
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
    public final boolean c(fe6 fe6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ol8 ol8Var = fe6Var.a;
        ce3 ce3Var = (ce3) this.o.get(ol8Var);
        ce3Var.getClass();
        int b = b(ol8Var);
        ce3 ce3Var2 = (ce3) this.o.get(ol8Var);
        ce3Var2.getClass();
        boolean z4 = b >= ce3Var2.c;
        if (ol8Var.equals(ol8.c)) {
            return !z4;
        }
        xxb xxbVar = fe6Var.b;
        xw6 xw6Var = xxbVar.m(xxbVar.g(fe6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (xw6Var != null) {
            String scheme = xw6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = fe6Var.e;
                if (f > 1.0f) {
                    j = Math.min(hic.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = fe6Var.d;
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
                                bmd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ce3Var.b && fe6Var.d < 500000) {
                                bmd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ce3Var.b = z3;
                        if (!z3) {
                            bmd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ce3Var.b) {
                            bmd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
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
        f = fe6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = fe6Var.d;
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
