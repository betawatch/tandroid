// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oe3 {
    public static final mh9 q;
    public final n0c a;
    public final l0c b;
    public final kg0 c;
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
    public final gu5 n;
    public final ConcurrentHashMap o;
    public long p;

    static {
        au5 au5Var = cu5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        e4f.a(6, objArr);
        q = cu5.o(6, objArr);
    }

    public oe3(kg0 kg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new n0c();
        this.b = new l0c();
        this.c = kg0Var;
        this.d = wkc.T(i);
        this.e = wkc.T(i2);
        this.f = wkc.T(i3);
        this.g = wkc.T(i4);
        this.h = wkc.T(i5);
        this.i = wkc.T(i6);
        this.j = wkc.T(i7);
        this.k = wkc.T(i8);
        this.l = z;
        this.m = wkc.T(0L);
        this.o = new ConcurrentHashMap();
        this.n = gu5.b(map);
        this.p = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        p5f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(jo8 jo8Var) {
        int i;
        ne3 ne3Var = (ne3) this.o.get(jo8Var);
        ne3Var.getClass();
        synchronized (ne3Var) {
            i = ne3Var.d;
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
    public final boolean c(ag6 ag6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        jo8 jo8Var = ag6Var.a;
        ne3 ne3Var = (ne3) this.o.get(jo8Var);
        ne3Var.getClass();
        int b = b(jo8Var);
        ne3 ne3Var2 = (ne3) this.o.get(jo8Var);
        ne3Var2.getClass();
        boolean z4 = b >= ne3Var2.c;
        if (jo8Var.equals(jo8.c)) {
            return !z4;
        }
        o0c o0cVar = ag6Var.b;
        ty6 ty6Var = o0cVar.m(o0cVar.g(ag6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (ty6Var != null) {
            String scheme = ty6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || q.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ag6Var.e;
                if (f > 1.0f) {
                    j = Math.min(wkc.D(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ag6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.l : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        kg0 kg0Var = this.c;
                        synchronized (kg0Var) {
                            i = kg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ne3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                ood.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ne3Var.b && ag6Var.d < 500000) {
                                ood.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ne3Var.b = z3;
                        if (!z3) {
                            ood.e("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ne3Var.b) {
                            ood.f("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ne3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ne3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ne3Var.b = false;
                }
                return ne3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ag6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ag6Var.d;
        if (j3 >= max) {
        }
        return ne3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.o.isEmpty();
        kg0 kg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (kg0Var) {
                kg0Var.C(0);
            }
        } else {
            Iterator it = this.o.values().iterator();
            while (it.hasNext()) {
                i += ((ne3) it.next()).c;
            }
            kg0Var.C(i);
        }
    }
}
