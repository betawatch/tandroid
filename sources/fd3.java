// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fd3 {
    public static final wd9 r;
    public final yye a;
    public final wye b;
    public final vg0 c;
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
    public final zr5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        mp4 mp4Var = vr5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        q5i.a(6, objArr);
        r = vr5.o(6, objArr);
    }

    public fd3(vg0 vg0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new yye();
        this.b = new wye();
        this.c = vg0Var;
        this.d = pjf.X(i);
        this.e = pjf.X(i2);
        this.f = pjf.X(i3);
        this.g = pjf.X(i4);
        this.h = pjf.X(i5);
        this.i = pjf.X(i6);
        this.j = pjf.X(i7);
        this.k = pjf.X(i8);
        this.l = -1;
        this.m = z;
        this.n = pjf.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = zr5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        a7i.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(sl8 sl8Var) {
        int i;
        ed3 ed3Var = (ed3) this.p.get(sl8Var);
        ed3Var.getClass();
        synchronized (ed3Var) {
            i = ed3Var.d;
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
    public final boolean c(qd6 qd6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        sl8 sl8Var = qd6Var.a;
        ed3 ed3Var = (ed3) this.p.get(sl8Var);
        ed3Var.getClass();
        int b = b(sl8Var);
        ed3 ed3Var2 = (ed3) this.p.get(sl8Var);
        ed3Var2.getClass();
        boolean z4 = b >= ed3Var2.c;
        if (sl8Var.equals(sl8.c)) {
            return !z4;
        }
        zye zyeVar = qd6Var.b;
        sw6 sw6Var = zyeVar.m(zyeVar.g(qd6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (sw6Var != null) {
            String scheme = sw6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = qd6Var.e;
                if (f > 1.0f) {
                    j = Math.min(pjf.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = qd6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.m : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        vg0 vg0Var = this.c;
                        synchronized (vg0Var) {
                            i = vg0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ed3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                log.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ed3Var.b && qd6Var.d < 500000) {
                                log.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ed3Var.b = z3;
                        if (!z3) {
                            log.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ed3Var.b) {
                            log.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ed3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ed3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ed3Var.b = false;
                }
                return ed3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = qd6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = qd6Var.d;
        if (j3 >= max) {
        }
        return ed3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        vg0 vg0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (vg0Var) {
                vg0Var.C(0);
            }
        } else {
            Iterator it = this.p.values().iterator();
            while (it.hasNext()) {
                i += ((ed3) it.next()).c;
            }
            vg0Var.C(i);
        }
    }
}
