// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ug3 {
    public static final hp9 r;
    public final tac a;
    public final rac b;
    public final wg0 c;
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
    public final yz5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        xu4 xu4Var = uz5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        ygf.a(6, objArr);
        r = uz5.o(6, objArr);
    }

    public ug3(wg0 wg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new tac();
        this.b = new rac();
        this.c = wg0Var;
        this.d = ovc.X(i);
        this.e = ovc.X(i2);
        this.f = ovc.X(i3);
        this.g = ovc.X(i4);
        this.h = ovc.X(i5);
        this.i = ovc.X(i6);
        this.j = ovc.X(i7);
        this.k = ovc.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ovc.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = yz5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        nif.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(wv8 wv8Var) {
        int i;
        tg3 tg3Var = (tg3) this.p.get(wv8Var);
        tg3Var.getClass();
        synchronized (tg3Var) {
            i = tg3Var.d;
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
    public final boolean c(em6 em6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        wv8 wv8Var = em6Var.a;
        tg3 tg3Var = (tg3) this.p.get(wv8Var);
        tg3Var.getClass();
        int b = b(wv8Var);
        tg3 tg3Var2 = (tg3) this.p.get(wv8Var);
        tg3Var2.getClass();
        boolean z4 = b >= tg3Var2.c;
        if (wv8Var.equals(wv8.c)) {
            return !z4;
        }
        uac uacVar = em6Var.b;
        b57 b57Var = uacVar.m(uacVar.g(em6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (b57Var != null) {
            String scheme = b57Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = em6Var.e;
                if (f > 1.0f) {
                    j = Math.min(ovc.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = em6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.m : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        wg0 wg0Var = this.c;
                        synchronized (wg0Var) {
                            i = wg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            tg3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                v0e.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!tg3Var.b && em6Var.d < 500000) {
                                v0e.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        tg3Var.b = z3;
                        if (!z3) {
                            v0e.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!tg3Var.b) {
                            v0e.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    tg3Var.b = z3;
                    if (!z3) {
                    }
                    if (!tg3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    tg3Var.b = false;
                }
                return tg3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = em6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = em6Var.d;
        if (j3 >= max) {
        }
        return tg3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        wg0 wg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (wg0Var) {
                wg0Var.C(0);
            }
        } else {
            Iterator it = this.p.values().iterator();
            while (it.hasNext()) {
                i += ((tg3) it.next()).c;
            }
            wg0Var.C(i);
        }
    }
}
