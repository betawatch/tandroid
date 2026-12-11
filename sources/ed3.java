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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ed3 implements yt3 {
    public final Set E;
    public int F;
    public l84 G;
    public ad3 H;
    public ad3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public zn8 M;
    public volatile d1 N;
    public final UUID a;
    public final ul4 b;
    public final hl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final jj2 n;
    public final wff r;
    public final dd3 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public ed3(UUID uuid, hl4 hl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, wff wffVar) {
        uuid.getClass();
        g5f.e("Use C.CLEARKEY_UUID instead", !x61.c.equals(uuid));
        this.a = uuid;
        this.b = yu4.d;
        this.c = hl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = wffVar;
        this.n = new jj2((byte) 20);
        this.s = new dd3((Object) this, (byte) 0);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(ad3 ad3Var) {
        ad3Var.p();
        if (ad3Var.p != 1) {
            return false;
        }
        rt3 g = ad3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || nse.c(cause);
    }

    public static ArrayList i(qt3 qt3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(qt3Var.d);
        for (int i = 0; i < qt3Var.d; i++) {
            pt3 pt3Var = qt3Var.a[i];
            if ((pt3Var.a(uuid) || (x61.d.equals(uuid) && pt3Var.a(x61.c))) && (pt3Var.e != null || z)) {
                arrayList.add(pt3Var);
            }
        }
        return arrayList;
    }

    @Override // yt3
    public final void a() {
        l84 psfVar;
        k(true);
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
                    psfVar = new yu4(uuid);
                } catch (mic unused) {
                    hod.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    psfVar = new psf((byte) 18);
                }
                this.G = psfVar;
                psfVar.l(new xhd(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new mic(e);
            } catch (Exception e2) {
                throw new mic(e2);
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
            ((ad3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (wu4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final st3 b(Looper looper, vt3 vt3Var, sr4 sr4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        qt3 qt3Var = sr4Var.x;
        int i = 0;
        ad3 ad3Var = null;
        if (qt3Var == null) {
            int h = tl7.h(sr4Var.t);
            l84 l84Var = this.G;
            l84Var.getClass();
            if (l84Var.t() == 2) {
                HashSet hashSet = ny6.a;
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
            if (i != -1 && l84Var.t() != 1) {
                ad3 ad3Var2 = this.H;
                if (ad3Var2 == null) {
                    zt5 zt5Var = bu5.b;
                    ad3 g = g(dh9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    ad3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = i(qt3Var, this.a, false);
            if (arrayList.isEmpty()) {
                bd3 bd3Var = new bd3("Media does not support uuid: " + this.a);
                hod.d("DefaultDrmSessionMgr", "DRM error", bd3Var);
                if (vt3Var != null) {
                    vt3Var.d(bd3Var);
                }
                return new c74(new rt3(6003, bd3Var));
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
                ad3 ad3Var3 = (ad3) obj;
                if (Objects.equals(ad3Var3.a, arrayList)) {
                    ad3Var = ad3Var3;
                    break;
                }
            }
        } else {
            ad3Var = this.I;
        }
        if (ad3Var != null) {
            ad3Var.d(vt3Var);
            return ad3Var;
        }
        ad3 g2 = g(arrayList, false, vt3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // yt3
    public final st3 c(vt3 vt3Var, sr4 sr4Var) {
        k(false);
        g5f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, vt3Var, sr4Var, true);
    }

    @Override // yt3
    public final xt3 e(vt3 vt3Var, sr4 sr4Var) {
        g5f.p(this.F > 0);
        this.J.getClass();
        cd3 cd3Var = new cd3(this, vt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new gx2(cd3Var, sr4Var, (byte) 26));
        return cd3Var;
    }

    public final ad3 f(List list, boolean z, vt3 vt3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        l84 l84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        zn8 zn8Var = this.M;
        zn8Var.getClass();
        ad3 ad3Var = new ad3(this.a, l84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, zn8Var);
        ad3Var.d(vt3Var);
        if (this.w != -9223372036854775807L) {
            ad3Var.d(null);
        }
        return ad3Var;
    }

    public final ad3 g(List list, boolean z, vt3 vt3Var, boolean z2) {
        ad3 f = f(list, z, vt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            bic it = nu5.q(set).iterator();
            while (it.hasNext()) {
                ((st3) it.next()).c(null);
            }
            f.c(vt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, vt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                bic it2 = nu5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((cd3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    bic it3 = nu5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((st3) it3.next()).c(null);
                    }
                }
                f.c(vt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, vt3Var);
            }
        }
        return f;
    }

    @Override // yt3
    public final void h(Looper looper, zn8 zn8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                g5f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = zn8Var;
    }

    public final void j() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            l84 l84Var = this.G;
            l84Var.getClass();
            l84Var.release();
            this.G = null;
        }
    }

    public final void k(boolean z) {
        if (z && this.J == null) {
            hod.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            hod.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // yt3
    public final void release() {
        k(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ad3) arrayList.get(i2)).c(null);
            }
        }
        bic it = nu5.q(this.y).iterator();
        while (it.hasNext()) {
            ((cd3) it.next()).release();
        }
        j();
    }

    @Override // yt3
    public final int x(sr4 sr4Var) {
        k(false);
        l84 l84Var = this.G;
        l84Var.getClass();
        int t = l84Var.t();
        qt3 qt3Var = sr4Var.x;
        if (qt3Var == null) {
            int h = tl7.h(sr4Var.t);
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
            if (i(qt3Var, uuid, true).isEmpty()) {
                if (qt3Var.d == 1 && qt3Var.a[0].a(x61.c)) {
                    hod.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = qt3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
