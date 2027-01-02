// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bc3 {
    public static final da9 r;
    public final cze a;
    public final aze b;
    public final ug0 c;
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
    public final bq5 o;
    public final ConcurrentHashMap p;
    public long q;

    static {
        sn4 sn4Var = xp5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        s5i.a(6, objArr);
        r = xp5.o(6, objArr);
    }

    public bc3(ug0 ug0Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, Map map) {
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
        this.a = new cze();
        this.b = new aze();
        this.c = ug0Var;
        this.d = ojf.X(i);
        this.e = ojf.X(i2);
        this.f = ojf.X(i3);
        this.g = ojf.X(i4);
        this.h = ojf.X(i5);
        this.i = ojf.X(i6);
        this.j = ojf.X(i7);
        this.k = ojf.X(i8);
        this.l = -1;
        this.m = z;
        this.n = ojf.X(0L);
        this.p = new ConcurrentHashMap();
        this.o = bq5.b(map);
        this.q = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        d7i.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    public final int b(yi8 yi8Var) {
        int i;
        ac3 ac3Var = (ac3) this.p.get(yi8Var);
        ac3Var.getClass();
        synchronized (ac3Var) {
            i = ac3Var.d;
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
    public final boolean c(ob6 ob6Var) {
        boolean z;
        long j;
        long j2;
        float f;
        long max;
        long j3;
        boolean z2;
        boolean z3;
        int i;
        yi8 yi8Var = ob6Var.a;
        ac3 ac3Var = (ac3) this.p.get(yi8Var);
        ac3Var.getClass();
        int b = b(yi8Var);
        ac3 ac3Var2 = (ac3) this.p.get(yi8Var);
        ac3Var2.getClass();
        boolean z4 = b >= ac3Var2.c;
        if (yi8Var.equals(yi8.c)) {
            return !z4;
        }
        dze dzeVar = ob6Var.b;
        ku6 ku6Var = dzeVar.m(dzeVar.g(ob6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (ku6Var != null) {
            String scheme = ku6Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || r.contains(scheme)) {
                z = true;
                if (z) {
                    j = this.d;
                    j2 = this.f;
                } else {
                    j = this.e;
                    j2 = this.g;
                }
                f = ob6Var.e;
                if (f > 1.0f) {
                    j = Math.min(ojf.F(j, f), j2);
                }
                max = Math.max(j, 500000L);
                j3 = ob6Var.d;
                if (j3 >= max) {
                    boolean z5 = z ? this.m : false;
                    Runtime runtime = Runtime.getRuntime();
                    long maxMemory = runtime.maxMemory();
                    if (runtime.totalMemory() >= maxMemory) {
                        long freeMemory = runtime.freeMemory();
                        ug0 ug0Var = this.c;
                        synchronized (ug0Var) {
                            i = ug0Var.c << 16;
                        }
                        if (freeMemory + i < maxMemory / 25) {
                            z2 = false;
                            z3 = (z5 && z2) || !z4;
                            ac3Var.b = z3;
                            if (!z3 && z5 && !z2) {
                                dog.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                            }
                            if (!ac3Var.b && ob6Var.d < 500000) {
                                dog.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                            }
                        }
                    }
                    z2 = true;
                    if (z5) {
                        ac3Var.b = z3;
                        if (!z3) {
                            dog.f("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
                        }
                        if (!ac3Var.b) {
                            dog.g("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                        }
                    }
                    ac3Var.b = z3;
                    if (!z3) {
                    }
                    if (!ac3Var.b) {
                    }
                } else if (j3 >= j2 || z4) {
                    ac3Var.b = false;
                }
                return ac3Var.b;
            }
        }
        z = false;
        if (z) {
        }
        f = ob6Var.e;
        if (f > 1.0f) {
        }
        max = Math.max(j, 500000L);
        j3 = ob6Var.d;
        if (j3 >= max) {
        }
        return ac3Var.b;
    }

    public final void d() {
        boolean isEmpty = this.p.isEmpty();
        ug0 ug0Var = this.c;
        int i = 0;
        if (isEmpty) {
            synchronized (ug0Var) {
                ug0Var.C(0);
            }
        } else {
            Iterator it = this.p.values().iterator();
            while (it.hasNext()) {
                i += ((ac3) it.next()).c;
            }
            ug0Var.C(i);
        }
    }
}
