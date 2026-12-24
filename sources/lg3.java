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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lg3 implements ly3 {
    public final Set H;
    public int I;
    public id4 J;
    public hg3 K;
    public hg3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public jx8 P;
    public volatile c1 Q;
    public final UUID a;
    public final jr4 b;
    public final vq4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ab7 n;
    public final sye r;
    public final fxd s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public lg3(UUID uuid, vq4 vq4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, sye syeVar) {
        uuid.getClass();
        alf.e("Use C.CLEARKEY_UUID instead", !r81.c.equals(uuid));
        this.a = uuid;
        this.b = x05.d;
        this.c = vq4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = syeVar;
        this.n = new ab7((byte) 21);
        this.s = new fxd((Object) this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(hg3 hg3Var) {
        hg3Var.p();
        if (hg3Var.p != 1) {
            return false;
        }
        ey3 g = hg3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || h8f.c(cause);
    }

    public static ArrayList f(dy3 dy3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(dy3Var.d);
        for (int i = 0; i < dy3Var.d; i++) {
            cy3 cy3Var = dy3Var.a[i];
            if ((cy3Var.a(uuid) || (r81.d.equals(uuid) && cy3Var.a(r81.c))) && (cy3Var.e != null || z)) {
                arrayList.add(cy3Var);
            }
        }
        return arrayList;
    }

    @Override // ly3
    public final int E0(ix4 ix4Var) {
        j(false);
        id4 id4Var = this.J;
        id4Var.getClass();
        int B = id4Var.B();
        dy3 dy3Var = ix4Var.x;
        if (dy3Var == null) {
            int h = zt7.h(ix4Var.t);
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
            if (f(dy3Var, uuid, true).isEmpty()) {
                if (dy3Var.d == 1 && dy3Var.a[0].a(r81.c)) {
                    j3e.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = dy3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (v05.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fy3 a(Looper looper, iy3 iy3Var, ix4 ix4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        dy3 dy3Var = ix4Var.x;
        int i = 0;
        hg3 hg3Var = null;
        if (dy3Var == null) {
            int h = zt7.h(ix4Var.t);
            id4 id4Var = this.J;
            id4Var.getClass();
            if (id4Var.B() == 2) {
                HashSet hashSet = t67.a;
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
            if (i != -1 && id4Var.B() != 1) {
                hg3 hg3Var2 = this.K;
                if (hg3Var2 == null) {
                    bw4 bw4Var = b16.b;
                    hg3 e = e(zq9.e, true, null, z);
                    this.x.add(e);
                    this.K = e;
                } else {
                    hg3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = f(dy3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ig3 ig3Var = new ig3("Media does not support uuid: " + this.a);
                j3e.e("DefaultDrmSessionMgr", "DRM error", ig3Var);
                if (iy3Var != null) {
                    iy3Var.d(ig3Var);
                }
                return new vb4(new ey3(6003, ig3Var));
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
                hg3 hg3Var3 = (hg3) obj;
                if (Objects.equals(hg3Var3.a, arrayList)) {
                    hg3Var = hg3Var3;
                    break;
                }
            }
        } else {
            hg3Var = this.L;
        }
        if (hg3Var != null) {
            hg3Var.d(iy3Var);
            return hg3Var;
        }
        hg3 e2 = e(arrayList, false, iy3Var, z);
        if (!this.e) {
            this.L = e2;
        }
        this.x.add(e2);
        return e2;
    }

    public final hg3 c(List list, boolean z, iy3 iy3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        id4 id4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        jx8 jx8Var = this.P;
        jx8Var.getClass();
        hg3 hg3Var = new hg3(this.a, id4Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, jx8Var);
        hg3Var.d(iy3Var);
        if (this.w != -9223372036854775807L) {
            hg3Var.d(null);
        }
        return hg3Var;
    }

    @Override // ly3
    public final void d() {
        id4 cyfVar;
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
                    cyfVar = new x05(uuid);
                } catch (qvc unused) {
                    j3e.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    cyfVar = new cyf((byte) 19);
                }
                this.J = cyfVar;
                cyfVar.e(new ew6(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new qvc(e);
            } catch (Exception e2) {
                throw new qvc(e2);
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
            ((hg3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    public final hg3 e(List list, boolean z, iy3 iy3Var, boolean z2) {
        hg3 c = c(list, z, iy3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            fvc it = n16.q(set).iterator();
            while (it.hasNext()) {
                ((fy3) it.next()).c(null);
            }
            c.c(iy3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, iy3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                fvc it2 = n16.q(set2).iterator();
                while (it2.hasNext()) {
                    ((jg3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    fvc it3 = n16.q(set).iterator();
                    while (it3.hasNext()) {
                        ((fy3) it3.next()).c(null);
                    }
                }
                c.c(iy3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, iy3Var);
            }
        }
        return c;
    }

    @Override // ly3
    public final fy3 g(iy3 iy3Var, ix4 ix4Var) {
        j(false);
        alf.q(this.I > 0);
        this.M.getClass();
        return a(this.M, iy3Var, ix4Var, true);
    }

    @Override // ly3
    public final ky3 h(iy3 iy3Var, ix4 ix4Var) {
        alf.q(this.I > 0);
        this.M.getClass();
        jg3 jg3Var = new jg3(this, iy3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new a03(jg3Var, ix4Var, (byte) 26));
        return jg3Var;
    }

    @Override // ly3
    public final void h0(Looper looper, jx8 jx8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                alf.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = jx8Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            id4 id4Var = this.J;
            id4Var.getClass();
            id4Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            j3e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            j3e.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // ly3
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
                ((hg3) arrayList.get(i2)).c(null);
            }
        }
        fvc it = n16.q(this.y).iterator();
        while (it.hasNext()) {
            ((jg3) it.next()).release();
        }
        i();
    }
}
