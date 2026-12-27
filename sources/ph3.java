// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ph3 {
    public static final up9 r;
    public final mud a;
    public final kud b;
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
    public final v06 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        uv4 uv4Var = r06.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        g1h.a(6, objArr);
        r = r06.o(6, objArr);
    }

    public ph3(uh0 uh0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new mud();
        this.b = new kud();
        this.c = uh0Var;
        this.d = ufe.X(i);
        this.e = ufe.X(i2);
        this.f = ufe.X(i3);
        this.g = ufe.X(i4);
        this.h = ufe.X(i5);
        this.i = ufe.X(i6);
        this.j = ufe.X(i7);
        this.k = ufe.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ufe.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = v06.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        v2h.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(ew8 ew8Var) {
        int i;
        oh3 oh3Var = (oh3) this.p.get(ew8Var);
        oh3Var.getClass();
        synchronized (oh3Var) {
            i = oh3Var.d;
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
    public final boolean c(en6 en6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        ew8 ew8Var = en6Var.a;
        oh3 oh3Var = (oh3) this.p.get(ew8Var);
        oh3Var.getClass();
        int b = b(ew8Var);
        oh3 oh3Var2 = (oh3) this.p.get(ew8Var);
        oh3Var2.getClass();
        boolean z4 = b >= oh3Var2.c;
        if (ew8Var.equals(ew8.c)) {
            return !z4;
        }
        nud nudVar = en6Var.b;
        s57 s57Var = nudVar.m(nudVar.g(en6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (s57Var != null) {
            String scheme = s57Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = en6Var.e;
                if (f > 1.0f) {
                    j = Math.min(ufe.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = en6Var.d;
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
                            oh3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                flf.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!oh3Var.b && en6Var.d < 500000) {
                                flf.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        oh3Var.b = z3;
                        if (!z3) {
                            flf.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!oh3Var.b) {
                            flf.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    oh3Var.b = z3;
                    if (!z3) {
                    }
                    if (!oh3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    oh3Var.b = false;
                }
                return oh3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = en6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = en6Var.d;
        if (j3 >= max) {
        }
        return oh3Var.b;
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
                i += ((oh3) it.next()).c;
            }
            uh0Var.C(i);
        }
    }
}
