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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sd3 implements pu3 {
    public final Set E;
    public int F;
    public c94 G;
    public od3 H;
    public od3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public fp8 M;
    public volatile d1 N;
    public final UUID a;
    public final lm4 b;
    public final wl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final vj2 n;
    public final cif r;
    public final pv2 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sd3(UUID uuid, wl4 wl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, cif cifVar) {
        uuid.getClass();
        o7f.e("Use C.CLEARKEY_UUID instead", !a71.c.equals(uuid));
        this.a = uuid;
        this.b = rv4.d;
        this.c = wl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = cifVar;
        this.n = new vj2((byte) 20);
        this.s = new pv2(this);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(od3 od3Var) {
        od3Var.p();
        if (od3Var.p != 1) {
            return false;
        }
        iu3 g = od3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || yue.c(cause);
    }

    public static ArrayList h(hu3 hu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(hu3Var.d);
        for (int i = 0; i < hu3Var.d; i++) {
            gu3 gu3Var = hu3Var.a[i];
            if ((gu3Var.a(uuid) || (a71.d.equals(uuid) && gu3Var.a(a71.c))) && (gu3Var.e != null || z)) {
                arrayList.add(gu3Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pu3
    public final void a() {
        c94 wufVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i != 0) {
            return;
        }
        int i2 = 0;
        Object[] objArr = 0;
        if (this.G == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    try {
                        wufVar = new rv4(uuid);
                    } catch (Exception e) {
                        throw new qkc(e);
                    }
                } catch (UnsupportedSchemeException e2) {
                    throw new qkc(e2);
                }
            } catch (qkc unused) {
                nqd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                wufVar = new wuf((byte) 18);
            }
            this.G = wufVar;
            wufVar.k(new pd3(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.w == -9223372036854775807L) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.x;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((od3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (pv4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ju3 b(Looper looper, mu3 mu3Var, is4 is4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        hu3 hu3Var = is4Var.x;
        int i = 0;
        od3 od3Var = null;
        if (hu3Var == null) {
            int h = wm7.h(is4Var.t);
            c94 c94Var = this.G;
            c94Var.getClass();
            if (c94Var.v() == 2) {
                HashSet hashSet = oz6.a;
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
            if (i != -1 && c94Var.v() != 1) {
                od3 od3Var2 = this.H;
                if (od3Var2 == null) {
                    zu5 zu5Var = bv5.b;
                    od3 g = g(li9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    od3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(hu3Var, this.a, false);
            if (arrayList.isEmpty()) {
                qd3 qd3Var = new qd3("Media does not support uuid: " + this.a);
                nqd.d("DefaultDrmSessionMgr", "DRM error", qd3Var);
                if (mu3Var != null) {
                    mu3Var.d(qd3Var);
                }
                return new t74(new iu3(6003, qd3Var));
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
                od3 od3Var3 = (od3) obj;
                if (Objects.equals(od3Var3.a, arrayList)) {
                    od3Var = od3Var3;
                    break;
                }
            }
        } else {
            od3Var = this.I;
        }
        if (od3Var != null) {
            od3Var.d(mu3Var);
            return od3Var;
        }
        od3 g2 = g(arrayList, false, mu3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // pu3
    public final ju3 c(mu3 mu3Var, is4 is4Var) {
        j(false);
        o7f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, mu3Var, is4Var, true);
    }

    @Override // pu3
    public final ou3 e(mu3 mu3Var, is4 is4Var) {
        o7f.p(this.F > 0);
        this.J.getClass();
        rd3 rd3Var = new rd3(this, mu3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ty2(rd3Var, is4Var, (byte) 24));
        return rd3Var;
    }

    public final od3 f(List list, boolean z, mu3 mu3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        c94 c94Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        fp8 fp8Var = this.M;
        fp8Var.getClass();
        od3 od3Var = new od3(this.a, c94Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, fp8Var);
        od3Var.d(mu3Var);
        if (this.w != -9223372036854775807L) {
            od3Var.d(null);
        }
        return od3Var;
    }

    public final od3 g(List list, boolean z, mu3 mu3Var, boolean z2) {
        od3 f = f(list, z, mu3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            fkc it = nv5.q(set).iterator();
            while (it.hasNext()) {
                ((ju3) it.next()).c(null);
            }
            f.c(mu3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, mu3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                fkc it2 = nv5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((rd3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    fkc it3 = nv5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((ju3) it3.next()).c(null);
                    }
                }
                f.c(mu3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, mu3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            c94 c94Var = this.G;
            c94Var.getClass();
            c94Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            nqd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            nqd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // pu3
    public final void n(Looper looper, fp8 fp8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                o7f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = fp8Var;
    }

    @Override // pu3
    public final int o(is4 is4Var) {
        j(false);
        c94 c94Var = this.G;
        c94Var.getClass();
        int v = c94Var.v();
        hu3 hu3Var = is4Var.x;
        if (hu3Var == null) {
            int h = wm7.h(is4Var.t);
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
            if (h(hu3Var, uuid, true).isEmpty()) {
                if (hu3Var.d == 1 && hu3Var.a[0].a(a71.c)) {
                    nqd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = hu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return v;
    }

    @Override // pu3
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
                ((od3) arrayList.get(i2)).c(null);
            }
        }
        fkc it = nv5.q(this.y).iterator();
        while (it.hasNext()) {
            ((rd3) it.next()).release();
        }
        i();
    }
}
