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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hd3 implements fv3 {
    public final Set H;
    public int I;
    public n94 J;
    public dd3 K;
    public dd3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public mq8 P;
    public volatile c1 Q;
    public final UUID a;
    public final gn4 b;
    public final tm4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final gj2 n;
    public final d8i r;
    public final oag s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public hd3(UUID uuid, tm4 tm4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, d8i d8iVar) {
        uuid.getClass();
        wyh.e("Use C.CLEARKEY_UUID instead", !i71.c.equals(uuid));
        this.a = uuid;
        this.b = sw4.d;
        this.c = tm4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = d8iVar;
        this.n = new gj2((byte) 25);
        this.s = new oag(this);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean e(dd3 dd3Var) {
        dd3Var.p();
        if (dd3Var.p != 1) {
            return false;
        }
        yu3 g = dd3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || dmh.c(cause);
    }

    public static ArrayList h(xu3 xu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(xu3Var.d);
        for (int i = 0; i < xu3Var.d; i++) {
            wu3 wu3Var = xu3Var.a[i];
            if ((wu3Var.a(uuid) || (i71.d.equals(uuid) && wu3Var.a(i71.c))) && (wu3Var.e != null || z)) {
                arrayList.add(wu3Var);
            }
        }
        return arrayList;
    }

    @Override // fv3
    public final void a() {
        n94 wkiVar;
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
                    try {
                        wkiVar = new sw4(uuid);
                    } catch (UnsupportedSchemeException e) {
                        throw new d9f(e);
                    }
                } catch (Exception e2) {
                    throw new d9f(e2);
                }
            } catch (d9f unused) {
                tgg.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                wkiVar = new wki((byte) 19);
            }
            this.J = wkiVar;
            wkiVar.s(new kq6(this, (byte) 29));
            return;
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
            ((dd3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    @Override // fv3
    public final zu3 b(cv3 cv3Var, et4 et4Var) {
        j(false);
        wyh.q(this.I > 0);
        this.M.getClass();
        return c(this.M, cv3Var, et4Var, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (qw4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zu3 c(Looper looper, cv3 cv3Var, et4 et4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        xu3 xu3Var = et4Var.x;
        int i = 0;
        dd3 dd3Var = null;
        if (xu3Var == null) {
            int h = xn7.h(et4Var.t);
            n94 n94Var = this.J;
            n94Var.getClass();
            if (n94Var.I0() == 2) {
                HashSet hashSet = v07.a;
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
            if (i != -1 && n94Var.I0() != 1) {
                dd3 dd3Var2 = this.K;
                if (dd3Var2 == null) {
                    yr4 yr4Var = fv5.b;
                    dd3 g = g(gj9.e, true, null, z);
                    this.x.add(g);
                    this.K = g;
                } else {
                    dd3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = h(xu3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ed3 ed3Var = new ed3("Media does not support uuid: " + this.a);
                tgg.e("DefaultDrmSessionMgr", "DRM error", ed3Var);
                if (cv3Var != null) {
                    cv3Var.d(ed3Var);
                }
                return new a84(new yu3(6003, ed3Var));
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
                dd3 dd3Var3 = (dd3) obj;
                if (Objects.equals(dd3Var3.a, arrayList)) {
                    dd3Var = dd3Var3;
                    break;
                }
            }
        } else {
            dd3Var = this.L;
        }
        if (dd3Var != null) {
            dd3Var.d(cv3Var);
            return dd3Var;
        }
        dd3 g2 = g(arrayList, false, cv3Var, z);
        if (!this.e) {
            this.L = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // fv3
    public final ev3 d(cv3 cv3Var, et4 et4Var) {
        wyh.q(this.I > 0);
        this.M.getClass();
        gd3 gd3Var = new gd3(this, cv3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new zw2(gd3Var, et4Var, (byte) 26));
        return gd3Var;
    }

    public final dd3 f(List list, boolean z, cv3 cv3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        n94 n94Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        mq8 mq8Var = this.P;
        mq8Var.getClass();
        dd3 dd3Var = new dd3(this.a, n94Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, mq8Var);
        dd3Var.d(cv3Var);
        if (this.w != -9223372036854775807L) {
            dd3Var.d(null);
        }
        return dd3Var;
    }

    public final dd3 g(List list, boolean z, cv3 cv3Var, boolean z2) {
        dd3 f = f(list, z, cv3Var);
        boolean e = e(f);
        int i = this.w;
        Set set = this.H;
        if (e && !set.isEmpty()) {
            s8f it = rv5.q(set).iterator();
            while (it.hasNext()) {
                ((zu3) it.next()).c(null);
            }
            f.c(cv3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, cv3Var);
        }
        if (e(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                s8f it2 = rv5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((gd3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    s8f it3 = rv5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((zu3) it3.next()).c(null);
                    }
                }
                f.c(cv3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, cv3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            n94 n94Var = this.J;
            n94Var.getClass();
            n94Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            tgg.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            tgg.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // fv3
    public final void o(Looper looper, mq8 mq8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                wyh.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = mq8Var;
    }

    @Override // fv3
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
                ((dd3) arrayList.get(i2)).c(null);
            }
        }
        s8f it = rv5.q(this.y).iterator();
        while (it.hasNext()) {
            ((gd3) it.next()).release();
        }
        i();
    }

    @Override // fv3
    public final int v(et4 et4Var) {
        j(false);
        n94 n94Var = this.J;
        n94Var.getClass();
        int I0 = n94Var.I0();
        xu3 xu3Var = et4Var.x;
        if (xu3Var == null) {
            int h = xn7.h(et4Var.t);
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
            if (h(xu3Var, uuid, true).isEmpty()) {
                if (xu3Var.d == 1 && xu3Var.a[0].a(i71.c)) {
                    tgg.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = xu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return I0;
    }
}
