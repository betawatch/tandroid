// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ee3 {
    public static final te9 q;
    public final vxb a;
    public final txb b;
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
    public final os5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        is5 is5Var = ks5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        l1f.a(6, objArr);
        q = ks5.o(6, objArr);
    }

    public ee3(ag0 ag0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.c = ag0Var;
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
        this.n = os5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        v2f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ol8 ol8Var) {
        int i;
        de3 de3Var = (de3) this.o.get(ol8Var);
        de3Var.getClass();
        synchronized (de3Var) {
            i = de3Var.d;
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
    public final boolean c(ge6 ge6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ol8 ol8Var = ge6Var.a;
        de3 de3Var = (de3) this.o.get(ol8Var);
        de3Var.getClass();
        int b = b(ol8Var);
        de3 de3Var2 = (de3) this.o.get(ol8Var);
        de3Var2.getClass();
        boolean z4 = b >= de3Var2.c;
        if (ol8Var.equals(ol8.c)) {
            return !z4;
        }
        wxb wxbVar = ge6Var.b;
        yw6 yw6Var = wxbVar.m(wxbVar.g(ge6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (yw6Var != null) {
            String scheme = yw6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ge6Var.e;
                if (f > 1.0f) {
                    j = Math.min(hic.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ge6Var.d;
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
                            de3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                amd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!de3Var.b && ge6Var.d < 500000) {
                                amd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        de3Var.b = z3;
                        if (!z3) {
                            amd.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!de3Var.b) {
                            amd.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    de3Var.b = z3;
                    if (!z3) {
                    }
                    if (!de3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    de3Var.b = false;
                }
                return de3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ge6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ge6Var.d;
        if (j3 >= max) {
        }
        return de3Var.b;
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
                i += ((de3) it.next()).c;
            }
            ag0Var.C(i);
        }
    }
}
