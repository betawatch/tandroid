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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dg3 implements fy3 {
    public final Set H;
    public int I;
    public bd4 J;
    public zf3 K;
    public zf3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public ex8 P;
    public volatile c1 Q;
    public final UUID a;
    public final ar4 b;
    public final mq4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final sa7 n;
    public final yhg r;
    public final g4a s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public dg3(UUID uuid, mq4 mq4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, yhg yhgVar) {
        uuid.getClass();
        i4h.e("Use C.CLEARKEY_UUID instead", !l81.c.equals(uuid));
        this.a = uuid;
        this.b = r05.d;
        this.c = mq4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = yhgVar;
        this.n = new sa7((byte) 21);
        this.s = new g4a((Object) this, (byte) 29);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(zf3 zf3Var) {
        zf3Var.p();
        if (zf3Var.p != 1) {
            return false;
        }
        yx3 g = zf3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || org.c(cause);
    }

    public static ArrayList h(xx3 xx3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(xx3Var.d);
        for (int i = 0; i < xx3Var.d; i++) {
            wx3 wx3Var = xx3Var.a[i];
            if ((wx3Var.a(uuid) || (l81.d.equals(uuid) && wx3Var.a(l81.c))) && (wx3Var.e != null || z)) {
                arrayList.add(wx3Var);
            }
        }
        return arrayList;
    }

    @Override // fy3
    public final int C0(cx4 cx4Var) {
        j(false);
        bd4 bd4Var = this.J;
        bd4Var.getClass();
        int z = bd4Var.z();
        xx3 xx3Var = cx4Var.x;
        if (xx3Var == null) {
            int h = vt7.h(cx4Var.t);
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
            if (h(xx3Var, uuid, true).isEmpty()) {
                if (xx3Var.d == 1 && xx3Var.a[0].a(l81.c)) {
                    rmf.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = xx3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return z;
    }

    @Override // fy3
    public final void N(Looper looper, ex8 ex8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                i4h.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = ex8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (p05.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zx3 a(Looper looper, cy3 cy3Var, cx4 cx4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        xx3 xx3Var = cx4Var.x;
        int i = 0;
        zf3 zf3Var = null;
        if (xx3Var == null) {
            int h = vt7.h(cx4Var.t);
            bd4 bd4Var = this.J;
            bd4Var.getClass();
            if (bd4Var.z() == 2) {
                HashSet hashSet = m67.a;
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
            if (i != -1 && bd4Var.z() != 1) {
                zf3 zf3Var2 = this.K;
                if (zf3Var2 == null) {
                    vv4 vv4Var = t06.b;
                    zf3 e = e(tq9.e, true, null, z);
                    this.x.add(e);
                    this.K = e;
                } else {
                    zf3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = h(xx3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ag3 ag3Var = new ag3("Media does not support uuid: " + this.a);
                rmf.e("DefaultDrmSessionMgr", "DRM error", ag3Var);
                if (cy3Var != null) {
                    cy3Var.d(ag3Var);
                }
                return new pb4(new yx3(6003, ag3Var));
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
                zf3 zf3Var3 = (zf3) obj;
                if (Objects.equals(zf3Var3.a, arrayList)) {
                    zf3Var = zf3Var3;
                    break;
                }
            }
        } else {
            zf3Var = this.L;
        }
        if (zf3Var != null) {
            zf3Var.d(cy3Var);
            return zf3Var;
        }
        zf3 e2 = e(arrayList, false, cy3Var, z);
        if (!this.e) {
            this.L = e2;
        }
        this.x.add(e2);
        return e2;
    }

    public final zf3 c(List list, boolean z, cy3 cy3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        bd4 bd4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        ex8 ex8Var = this.P;
        ex8Var.getClass();
        zf3 zf3Var = new zf3(this.a, bd4Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, ex8Var);
        zf3Var.d(cy3Var);
        if (this.w != -9223372036854775807L) {
            zf3Var.d(null);
        }
        return zf3Var;
    }

    @Override // fy3
    public final void d() {
        bd4 ihhVar;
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
                        ihhVar = new r05(uuid);
                    } catch (UnsupportedSchemeException e) {
                        throw new vee(e);
                    }
                } catch (Exception e2) {
                    throw new vee(e2);
                }
            } catch (vee unused) {
                rmf.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                ihhVar = new ihh((byte) 19);
            }
            this.J = ihhVar;
            ihhVar.s(new mgf((Object) this, (byte) 28));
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
            ((zf3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    public final zf3 e(List list, boolean z, cy3 cy3Var, boolean z2) {
        zf3 c = c(list, z, cy3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            jee it = f16.q(set).iterator();
            while (it.hasNext()) {
                ((zx3) it.next()).c(null);
            }
            c.c(cy3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, cy3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                jee it2 = f16.q(set2).iterator();
                while (it2.hasNext()) {
                    ((cg3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    jee it3 = f16.q(set).iterator();
                    while (it3.hasNext()) {
                        ((zx3) it3.next()).c(null);
                    }
                }
                c.c(cy3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, cy3Var);
            }
        }
        return c;
    }

    @Override // fy3
    public final zx3 f(cy3 cy3Var, cx4 cx4Var) {
        j(false);
        i4h.q(this.I > 0);
        this.M.getClass();
        return a(this.M, cy3Var, cx4Var, true);
    }

    @Override // fy3
    public final ey3 g(cy3 cy3Var, cx4 cx4Var) {
        i4h.q(this.I > 0);
        this.M.getClass();
        cg3 cg3Var = new cg3(this, cy3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new sz2(cg3Var, cx4Var, (byte) 26));
        return cg3Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            bd4 bd4Var = this.J;
            bd4Var.getClass();
            bd4Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            rmf.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            rmf.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // fy3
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
                ((zf3) arrayList.get(i2)).c(null);
            }
        }
        jee it = f16.q(this.y).iterator();
        while (it.hasNext()) {
            ((cg3) it.next()).release();
        }
        i();
    }
}
