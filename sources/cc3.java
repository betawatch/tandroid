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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cc3 implements xs3 {
    public final Set E;
    public int F;
    public k74 G;
    public zb3 H;
    public zb3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public wk8 M;
    public volatile d1 N;
    public final UUID a;
    public final kk4 b;
    public final wj4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ni2 n;
    public final qcf r;
    public final tr9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public cc3(UUID uuid, wj4 wj4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, qcf qcfVar) {
        uuid.getClass();
        x1f.e("Use C.CLEARKEY_UUID instead", !a61.c.equals(uuid));
        this.a = uuid;
        this.b = pt4.d;
        this.c = wj4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = qcfVar;
        this.n = new ni2((byte) 21);
        this.s = new tr9((Object) this, (byte) 28);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(zb3 zb3Var) {
        zb3Var.p();
        if (zb3Var.p != 1) {
            return false;
        }
        qs3 g = zb3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || ipe.c(cause);
    }

    public static ArrayList h(ps3 ps3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ps3Var.d);
        for (int i = 0; i < ps3Var.d; i++) {
            os3 os3Var = ps3Var.a[i];
            if ((os3Var.a(uuid) || (a61.d.equals(uuid) && os3Var.a(a61.c))) && (os3Var.e != null || z)) {
                arrayList.add(os3Var);
            }
        }
        return arrayList;
    }

    @Override // xs3
    public final void a() {
        k74 jpfVar;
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
                    jpfVar = new pt4(uuid);
                } catch (jfc unused) {
                    ald.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    jpfVar = new jpf((byte) 18);
                }
                this.G = jpfVar;
                jpfVar.m(new red(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new jfc(e);
            } catch (Exception e2) {
                throw new jfc(e2);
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
            ((zb3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (nt4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rs3 b(Looper looper, us3 us3Var, kq4 kq4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        ps3 ps3Var = kq4Var.x;
        int i = 0;
        zb3 zb3Var = null;
        if (ps3Var == null) {
            int h = pj7.h(kq4Var.t);
            k74 k74Var = this.G;
            k74Var.getClass();
            if (k74Var.w() == 2) {
                HashSet hashSet = kw6.a;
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
            if (i != -1 && k74Var.w() != 1) {
                zb3 zb3Var2 = this.H;
                if (zb3Var2 == null) {
                    nr5 nr5Var = pr5.b;
                    zb3 g = g(ce9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    zb3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(ps3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ac3 ac3Var = new ac3("Media does not support uuid: " + this.a);
                ald.d("DefaultDrmSessionMgr", "DRM error", ac3Var);
                if (us3Var != null) {
                    us3Var.d(ac3Var);
                }
                return new b64(new qs3(6003, ac3Var));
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
                zb3 zb3Var3 = (zb3) obj;
                if (Objects.equals(zb3Var3.a, arrayList)) {
                    zb3Var = zb3Var3;
                    break;
                }
            }
        } else {
            zb3Var = this.I;
        }
        if (zb3Var != null) {
            zb3Var.d(us3Var);
            return zb3Var;
        }
        zb3 g2 = g(arrayList, false, us3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // xs3
    public final rs3 c(us3 us3Var, kq4 kq4Var) {
        j(false);
        x1f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, us3Var, kq4Var, true);
    }

    public final zb3 e(List list, boolean z, us3 us3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        k74 k74Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        wk8 wk8Var = this.M;
        wk8Var.getClass();
        zb3 zb3Var = new zb3(this.a, k74Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, wk8Var);
        zb3Var.d(us3Var);
        if (this.w != -9223372036854775807L) {
            zb3Var.d(null);
        }
        return zb3Var;
    }

    @Override // xs3
    public final ws3 f(us3 us3Var, kq4 kq4Var) {
        x1f.p(this.F > 0);
        this.J.getClass();
        bc3 bc3Var = new bc3(this, us3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new fw2(bc3Var, kq4Var, (byte) 25));
        return bc3Var;
    }

    public final zb3 g(List list, boolean z, us3 us3Var, boolean z2) {
        zb3 e = e(list, z, us3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            yec it = bs5.q(set).iterator();
            while (it.hasNext()) {
                ((rs3) it.next()).c(null);
            }
            e.c(us3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, us3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                yec it2 = bs5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((bc3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    yec it3 = bs5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((rs3) it3.next()).c(null);
                    }
                }
                e.c(us3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, us3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            k74 k74Var = this.G;
            k74Var.getClass();
            k74Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            ald.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            ald.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // xs3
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
                ((zb3) arrayList.get(i2)).c(null);
            }
        }
        yec it = bs5.q(this.y).iterator();
        while (it.hasNext()) {
            ((bc3) it.next()).release();
        }
        i();
    }

    @Override // xs3
    public final void w(Looper looper, wk8 wk8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                x1f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = wk8Var;
    }

    @Override // xs3
    public final int x(kq4 kq4Var) {
        j(false);
        k74 k74Var = this.G;
        k74Var.getClass();
        int w = k74Var.w();
        ps3 ps3Var = kq4Var.x;
        if (ps3Var == null) {
            int h = pj7.h(kq4Var.t);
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
            if (h(ps3Var, uuid, true).isEmpty()) {
                if (ps3Var.d == 1 && ps3Var.a[0].a(a61.c)) {
                    ald.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ps3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return w;
    }
}
