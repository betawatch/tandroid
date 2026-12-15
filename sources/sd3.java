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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sd3 implements ou3 {
    public final Set E;
    public int F;
    public b94 G;
    public od3 H;
    public od3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public cp8 M;
    public volatile d1 N;
    public final UUID a;
    public final km4 b;
    public final vl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final vj2 n;
    public final yhf r;
    public final pv2 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sd3(UUID uuid, vl4 vl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, yhf yhfVar) {
        uuid.getClass();
        k7f.e("Use C.CLEARKEY_UUID instead", !a71.c.equals(uuid));
        this.a = uuid;
        this.b = ov4.d;
        this.c = vl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = yhfVar;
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
        hu3 g = od3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || uue.c(cause);
    }

    public static ArrayList h(gu3 gu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(gu3Var.d);
        for (int i = 0; i < gu3Var.d; i++) {
            fu3 fu3Var = gu3Var.a[i];
            if ((fu3Var.a(uuid) || (a71.d.equals(uuid) && fu3Var.a(a71.c))) && (fu3Var.e != null || z)) {
                arrayList.add(fu3Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ou3
    public final void a() {
        b94 sufVar;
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
                    sufVar = new ov4(uuid);
                } catch (mkc unused) {
                    jqd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    sufVar = new suf((byte) 18);
                }
                this.G = sufVar;
                sufVar.k(new pd3(this, objArr == true ? 1 : 0));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new mkc(e);
            } catch (Exception e2) {
                throw new mkc(e2);
            }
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
    
        if (mv4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final iu3 b(Looper looper, lu3 lu3Var, hs4 hs4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        gu3 gu3Var = hs4Var.x;
        int i = 0;
        od3 od3Var = null;
        if (gu3Var == null) {
            int h = tm7.h(hs4Var.t);
            b94 b94Var = this.G;
            b94Var.getClass();
            if (b94Var.v() == 2) {
                HashSet hashSet = lz6.a;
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
            if (i != -1 && b94Var.v() != 1) {
                od3 od3Var2 = this.H;
                if (od3Var2 == null) {
                    wu5 wu5Var = yu5.b;
                    od3 g = g(ii9.e, true, null, z);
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
            arrayList = h(gu3Var, this.a, false);
            if (arrayList.isEmpty()) {
                qd3 qd3Var = new qd3("Media does not support uuid: " + this.a);
                jqd.d("DefaultDrmSessionMgr", "DRM error", qd3Var);
                if (lu3Var != null) {
                    lu3Var.d(qd3Var);
                }
                return new s74(new hu3(6003, qd3Var));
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
            od3Var.d(lu3Var);
            return od3Var;
        }
        od3 g2 = g(arrayList, false, lu3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // ou3
    public final iu3 c(lu3 lu3Var, hs4 hs4Var) {
        j(false);
        k7f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, lu3Var, hs4Var, true);
    }

    @Override // ou3
    public final nu3 e(lu3 lu3Var, hs4 hs4Var) {
        k7f.p(this.F > 0);
        this.J.getClass();
        rd3 rd3Var = new rd3(this, lu3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ty2(rd3Var, hs4Var, (byte) 24));
        return rd3Var;
    }

    public final od3 f(List list, boolean z, lu3 lu3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        b94 b94Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        cp8 cp8Var = this.M;
        cp8Var.getClass();
        od3 od3Var = new od3(this.a, b94Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, cp8Var);
        od3Var.d(lu3Var);
        if (this.w != -9223372036854775807L) {
            od3Var.d(null);
        }
        return od3Var;
    }

    public final od3 g(List list, boolean z, lu3 lu3Var, boolean z2) {
        od3 f = f(list, z, lu3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            bkc it = kv5.q(set).iterator();
            while (it.hasNext()) {
                ((iu3) it.next()).c(null);
            }
            f.c(lu3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, lu3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                bkc it2 = kv5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((rd3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    bkc it3 = kv5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((iu3) it3.next()).c(null);
                    }
                }
                f.c(lu3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, lu3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            b94 b94Var = this.G;
            b94Var.getClass();
            b94Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            jqd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            jqd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // ou3
    public final void n(Looper looper, cp8 cp8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                k7f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = cp8Var;
    }

    @Override // ou3
    public final int o(hs4 hs4Var) {
        j(false);
        b94 b94Var = this.G;
        b94Var.getClass();
        int v = b94Var.v();
        gu3 gu3Var = hs4Var.x;
        if (gu3Var == null) {
            int h = tm7.h(hs4Var.t);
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
            if (h(gu3Var, uuid, true).isEmpty()) {
                if (gu3Var.d == 1 && gu3Var.a[0].a(a71.c)) {
                    jqd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = gu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return v;
    }

    @Override // ou3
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
        bkc it = kv5.q(this.y).iterator();
        while (it.hasNext()) {
            ((rd3) it.next()).release();
        }
        i();
    }
}
