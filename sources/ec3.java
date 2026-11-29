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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ec3 implements xs3 {
    public final Set E;
    public int F;
    public h74 G;
    public bc3 H;
    public bc3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public ti8 M;
    public volatile d1 N;
    public final UUID a;
    public final qj4 b;
    public final bj4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final si2 n;
    public final iaf r;
    public final rk6 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public ec3(UUID uuid, bj4 bj4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, iaf iafVar) {
        uuid.getClass();
        kze.e("Use C.CLEARKEY_UUID instead", !o61.c.equals(uuid));
        this.a = uuid;
        this.b = ss4.d;
        this.c = bj4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = iafVar;
        this.n = new si2((byte) 21);
        this.s = new rk6(this, (byte) 24);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(bc3 bc3Var) {
        bc3Var.p();
        if (bc3Var.p != 1) {
            return false;
        }
        qs3 g = bc3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || vme.c(cause);
    }

    public static ArrayList h(ps3 ps3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ps3Var.d);
        for (int i = 0; i < ps3Var.d; i++) {
            os3 os3Var = ps3Var.a[i];
            if ((os3Var.a(uuid) || (o61.d.equals(uuid) && os3Var.a(o61.c))) && (os3Var.e != null || z)) {
                arrayList.add(os3Var);
            }
        }
        return arrayList;
    }

    @Override // xs3
    public final void a() {
        h74 bnfVar;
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
                    bnfVar = new ss4(uuid);
                } catch (idc unused) {
                    rid.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    bnfVar = new bnf((byte) 18);
                }
                this.G = bnfVar;
                bnfVar.m(new p15(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new idc(e);
            } catch (Exception e2) {
                throw new idc(e2);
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
            ((bc3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (qs4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rs3 b(Looper looper, us3 us3Var, np4 np4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        ps3 ps3Var = np4Var.x;
        int i = 0;
        bc3 bc3Var = null;
        if (ps3Var == null) {
            int h = hi7.h(np4Var.t);
            h74 h74Var = this.G;
            h74Var.getClass();
            if (h74Var.u() == 2) {
                HashSet hashSet = ev6.a;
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
            if (i != -1 && h74Var.u() != 1) {
                bc3 bc3Var2 = this.H;
                if (bc3Var2 == null) {
                    iq5 iq5Var = kq5.b;
                    bc3 g = g(bc9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    bc3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(ps3Var, this.a, false);
            if (arrayList.isEmpty()) {
                cc3 cc3Var = new cc3("Media does not support uuid: " + this.a);
                rid.d("DefaultDrmSessionMgr", "DRM error", cc3Var);
                if (us3Var != null) {
                    us3Var.d(cc3Var);
                }
                return new y54(new qs3(6003, cc3Var));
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
                bc3 bc3Var3 = (bc3) obj;
                if (Objects.equals(bc3Var3.a, arrayList)) {
                    bc3Var = bc3Var3;
                    break;
                }
            }
        } else {
            bc3Var = this.I;
        }
        if (bc3Var != null) {
            bc3Var.d(us3Var);
            return bc3Var;
        }
        bc3 g2 = g(arrayList, false, us3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // xs3
    public final rs3 c(us3 us3Var, np4 np4Var) {
        j(false);
        kze.p(this.F > 0);
        this.J.getClass();
        return b(this.J, us3Var, np4Var, true);
    }

    public final bc3 e(List list, boolean z, us3 us3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        h74 h74Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        ti8 ti8Var = this.M;
        ti8Var.getClass();
        bc3 bc3Var = new bc3(this.a, h74Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, ti8Var);
        bc3Var.d(us3Var);
        if (this.w != -9223372036854775807L) {
            bc3Var.d(null);
        }
        return bc3Var;
    }

    @Override // xs3
    public final ws3 f(us3 us3Var, np4 np4Var) {
        kze.p(this.F > 0);
        this.J.getClass();
        dc3 dc3Var = new dc3(this, us3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new hw2(dc3Var, np4Var, (byte) 27));
        return dc3Var;
    }

    public final bc3 g(List list, boolean z, us3 us3Var, boolean z2) {
        bc3 e = e(list, z, us3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            xcc it = wq5.q(set).iterator();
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
                xcc it2 = wq5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((dc3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    xcc it3 = wq5.q(set).iterator();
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
            h74 h74Var = this.G;
            h74Var.getClass();
            h74Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            rid.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            rid.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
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
                ((bc3) arrayList.get(i2)).c(null);
            }
        }
        xcc it = wq5.q(this.y).iterator();
        while (it.hasNext()) {
            ((dc3) it.next()).release();
        }
        i();
    }

    @Override // xs3
    public final void w(Looper looper, ti8 ti8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                kze.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = ti8Var;
    }

    @Override // xs3
    public final int x(np4 np4Var) {
        j(false);
        h74 h74Var = this.G;
        h74Var.getClass();
        int u = h74Var.u();
        ps3 ps3Var = np4Var.x;
        if (ps3Var == null) {
            int h = hi7.h(np4Var.t);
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
                if (ps3Var.d == 1 && ps3Var.a[0].a(o61.c)) {
                    rid.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ps3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return u;
    }
}
