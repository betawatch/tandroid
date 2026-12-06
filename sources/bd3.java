// default package

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bd3 implements wt3 {
    public final Set E;
    public int F;
    public i84 G;
    public xc3 H;
    public xc3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public cn8 M;
    public volatile d1 N;
    public final UUID a;
    public final ql4 b;
    public final dl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final fj2 n;
    public final lff r;
    public final ad3 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public bd3(UUID uuid, dl4 dl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, lff lffVar) {
        uuid.getClass();
        u4f.e("Use C.CLEARKEY_UUID instead", !s61.c.equals(uuid));
        this.a = uuid;
        this.b = vu4.d;
        this.c = dl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = lffVar;
        this.n = new fj2((byte) 20);
        this.s = new ad3((Object) this, (byte) 0);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(xc3 xc3Var) {
        xc3Var.p();
        if (xc3Var.p != 1) {
            return false;
        }
        pt3 g = xc3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || cse.c(cause);
    }

    public static ArrayList h(ot3 ot3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ot3Var.d);
        for (int i = 0; i < ot3Var.d; i++) {
            nt3 nt3Var = ot3Var.a[i];
            if ((nt3Var.a(uuid) || (s61.d.equals(uuid) && nt3Var.a(s61.c))) && (nt3Var.e != null || z)) {
                arrayList.add(nt3Var);
            }
        }
        return arrayList;
    }

    @Override // wt3
    public final void a() {
        i84 esfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i != 0) {
            return;
        }
        if (this.G == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    esfVar = new vu4(uuid);
                } catch (cic unused) {
                    vnd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    esfVar = new esf((byte) 18);
                }
                this.G = esfVar;
                esfVar.f(new in6(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new cic(e);
            } catch (Exception e2) {
                throw new cic(e2);
            }
        }
        if (this.w == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.x;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((xc3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (tu4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qt3 b(Looper looper, tt3 tt3Var, or4 or4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        ot3 ot3Var = or4Var.x;
        int i = 0;
        xc3 xc3Var = null;
        if (ot3Var == null) {
            int h = al7.h(or4Var.t);
            i84 i84Var = this.G;
            i84Var.getClass();
            if (i84Var.t() == 2) {
                HashSet hashSet = ux6.a;
            }
            int[] iArr = this.f;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i != -1 && i84Var.t() != 1) {
                xc3 xc3Var2 = this.H;
                if (xc3Var2 == null) {
                    ws5 ws5Var = ys5.b;
                    xc3 g = g(ig9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    xc3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(ot3Var, this.a, false);
            if (arrayList.isEmpty()) {
                yc3 yc3Var = new yc3("Media does not support uuid: " + this.a);
                vnd.d("DefaultDrmSessionMgr", "DRM error", yc3Var);
                if (tt3Var != null) {
                    tt3Var.d(yc3Var);
                }
                return new z64(new pt3(6003, yc3Var));
            }
        } else {
            arrayList = null;
        }
        if (this.e) {
            ArrayList arrayList2 = this.x;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i2);
                i2++;
                xc3 xc3Var3 = (xc3) obj;
                if (Objects.equals(xc3Var3.a, arrayList)) {
                    xc3Var = xc3Var3;
                    break;
                }
            }
        } else {
            xc3Var = this.I;
        }
        if (xc3Var != null) {
            xc3Var.d(tt3Var);
            return xc3Var;
        }
        xc3 g2 = g(arrayList, false, tt3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // wt3
    public final qt3 c(tt3 tt3Var, or4 or4Var) {
        j(false);
        u4f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, tt3Var, or4Var, true);
    }

    @Override // wt3
    public final vt3 e(tt3 tt3Var, or4 or4Var) {
        u4f.p(this.F > 0);
        this.J.getClass();
        zc3 zc3Var = new zc3(this, tt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new dx2(zc3Var, or4Var, (byte) 25));
        return zc3Var;
    }

    public final xc3 f(List list, boolean z, tt3 tt3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        i84 i84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        cn8 cn8Var = this.M;
        cn8Var.getClass();
        xc3 xc3Var = new xc3(this.a, i84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, cn8Var);
        xc3Var.d(tt3Var);
        if (this.w != -9223372036854775807L) {
            xc3Var.d(null);
        }
        return xc3Var;
    }

    public final xc3 g(List list, boolean z, tt3 tt3Var, boolean z2) {
        xc3 f = f(list, z, tt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            rhc it = kt5.q(set).iterator();
            while (it.hasNext()) {
                ((qt3) it.next()).c(null);
            }
            f.c(tt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, tt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                rhc it2 = kt5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((zc3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    rhc it3 = kt5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((qt3) it3.next()).c(null);
                    }
                }
                f.c(tt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, tt3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            i84 i84Var = this.G;
            i84Var.getClass();
            i84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            vnd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            vnd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // wt3
    public final void r(Looper looper, cn8 cn8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                u4f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = cn8Var;
    }

    @Override // wt3
    public final void release() {
        j(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((xc3) arrayList.get(i2)).c(null);
            }
        }
        rhc it = kt5.q(this.y).iterator();
        while (it.hasNext()) {
            ((zc3) it.next()).release();
        }
        i();
    }

    @Override // wt3
    public final int w(or4 or4Var) {
        j(false);
        i84 i84Var = this.G;
        i84Var.getClass();
        int t = i84Var.t();
        ot3 ot3Var = or4Var.x;
        if (ot3Var == null) {
            int h = al7.h(or4Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.L == null) {
            UUID uuid = this.a;
            if (h(ot3Var, uuid, true).isEmpty()) {
                if (ot3Var.d == 1 && ot3Var.a[0].a(s61.c)) {
                    vnd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ot3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
