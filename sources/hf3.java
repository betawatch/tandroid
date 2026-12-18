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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hf3 implements dx3 {
    public final Set H;
    public int I;
    public cc4 J;
    public ef3 K;
    public ef3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public wv8 P;
    public volatile c1 Q;
    public final UUID a;
    public final cq4 b;
    public final pp4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final yk2 n;
    public final ewe r;
    public final sud s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public hf3(UUID uuid, pp4 pp4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, ewe eweVar) {
        uuid.getClass();
        nif.e("Use C.CLEARKEY_UUID instead", !r71.c.equals(uuid));
        this.a = uuid;
        this.b = sz4.d;
        this.c = pp4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = eweVar;
        this.n = new yk2((byte) 22);
        this.s = new sud((Object) this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(ef3 ef3Var) {
        ef3Var.p();
        if (ef3Var.p != 1) {
            return false;
        }
        ww3 g = ef3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || u5f.c(cause);
    }

    public static ArrayList h(vw3 vw3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(vw3Var.d);
        for (int i = 0; i < vw3Var.d; i++) {
            uw3 uw3Var = vw3Var.a[i];
            if ((uw3Var.a(uuid) || (r71.d.equals(uuid) && uw3Var.a(r71.c))) && (uw3Var.e != null || z)) {
                arrayList.add(uw3Var);
            }
        }
        return arrayList;
    }

    @Override // dx3
    public final int X0(ew4 ew4Var) {
        j(false);
        cc4 cc4Var = this.J;
        cc4Var.getClass();
        int C = cc4Var.C();
        vw3 vw3Var = ew4Var.x;
        if (vw3Var == null) {
            int h = ns7.h(ew4Var.t);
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
        } else if (this.O == null) {
            UUID uuid = this.a;
            if (h(vw3Var, uuid, true).isEmpty()) {
                if (vw3Var.d == 1 && vw3Var.a[0].a(r71.c)) {
                    v0e.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = vw3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return C;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (qz4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xw3 a(Looper looper, ax3 ax3Var, ew4 ew4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        vw3 vw3Var = ew4Var.x;
        int i = 0;
        ef3 ef3Var = null;
        if (vw3Var == null) {
            int h = ns7.h(ew4Var.t);
            cc4 cc4Var = this.J;
            cc4Var.getClass();
            if (cc4Var.C() == 2) {
                HashSet hashSet = h57.a;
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
            if (i != -1 && cc4Var.C() != 1) {
                ef3 ef3Var2 = this.K;
                if (ef3Var2 == null) {
                    xu4 xu4Var = uz5.b;
                    ef3 e = e(hp9.e, true, null, z);
                    this.x.add(e);
                    this.K = e;
                } else {
                    ef3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = h(vw3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ff3 ff3Var = new ff3("Media does not support uuid: " + this.a);
                v0e.e("DefaultDrmSessionMgr", "DRM error", ff3Var);
                if (ax3Var != null) {
                    ax3Var.d(ff3Var);
                }
                return new oa4(new ww3(6003, ff3Var));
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
                ef3 ef3Var3 = (ef3) obj;
                if (Objects.equals(ef3Var3.a, arrayList)) {
                    ef3Var = ef3Var3;
                    break;
                }
            }
        } else {
            ef3Var = this.L;
        }
        if (ef3Var != null) {
            ef3Var.d(ax3Var);
            return ef3Var;
        }
        ef3 e2 = e(arrayList, false, ax3Var, z);
        if (!this.e) {
            this.L = e2;
        }
        this.x.add(e2);
        return e2;
    }

    public final ef3 c(List list, boolean z, ax3 ax3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        cc4 cc4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        wv8 wv8Var = this.P;
        wv8Var.getClass();
        ef3 ef3Var = new ef3(this.a, cc4Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, wv8Var);
        ef3Var.d(ax3Var);
        if (this.w != -9223372036854775807L) {
            ef3Var.d(null);
        }
        return ef3Var;
    }

    @Override // dx3
    public final void d() {
        cc4 pvfVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i != 0) {
            return;
        }
        if (this.J == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    pvfVar = new sz4(uuid);
                } catch (itc unused) {
                    v0e.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    pvfVar = new pvf((byte) 19);
                }
                this.J = pvfVar;
                pvfVar.e(new uu6(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new itc(e);
            } catch (Exception e2) {
                throw new itc(e2);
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
            ((ef3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    public final ef3 e(List list, boolean z, ax3 ax3Var, boolean z2) {
        ef3 c = c(list, z, ax3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            xsc it = g06.q(set).iterator();
            while (it.hasNext()) {
                ((xw3) it.next()).c(null);
            }
            c.c(ax3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, ax3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                xsc it2 = g06.q(set2).iterator();
                while (it2.hasNext()) {
                    ((gf3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    xsc it3 = g06.q(set).iterator();
                    while (it3.hasNext()) {
                        ((xw3) it3.next()).c(null);
                    }
                }
                c.c(ax3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, ax3Var);
            }
        }
        return c;
    }

    @Override // dx3
    public final xw3 f(ax3 ax3Var, ew4 ew4Var) {
        j(false);
        nif.q(this.I > 0);
        this.M.getClass();
        return a(this.M, ax3Var, ew4Var, true);
    }

    @Override // dx3
    public final cx3 g(ax3 ax3Var, ew4 ew4Var) {
        nif.q(this.I > 0);
        this.M.getClass();
        gf3 gf3Var = new gf3(this, ax3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new xy2(gf3Var, ew4Var, (byte) 25));
        return gf3Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            cc4 cc4Var = this.J;
            cc4Var.getClass();
            cc4Var.release();
            this.J = null;
        }
    }

    @Override // dx3
    public final void i0(Looper looper, wv8 wv8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                nif.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = wv8Var;
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            v0e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            v0e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // dx3
    public final void release() {
        j(true);
        int i = this.I - 1;
        this.I = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ef3) arrayList.get(i2)).c(null);
            }
        }
        xsc it = g06.q(this.y).iterator();
        while (it.hasNext()) {
            ((gf3) it.next()).release();
        }
        i();
    }
}
