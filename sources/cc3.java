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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cc3 implements ws3 {
    public final Set E;
    public int F;
    public j74 G;
    public zb3 H;
    public zb3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public yk8 M;
    public volatile d1 N;
    public final UUID a;
    public final kk4 b;
    public final wj4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ni2 n;
    public final rcf r;
    public final vr9 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public cc3(UUID uuid, wj4 wj4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, rcf rcfVar) {
        uuid.getClass();
        y1f.e("Use C.CLEARKEY_UUID instead", !a61.c.equals(uuid));
        this.a = uuid;
        this.b = ot4.d;
        this.c = wj4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = rcfVar;
        this.n = new ni2((byte) 21);
        this.s = new vr9((Object) this, (byte) 28);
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
        ps3 g = zb3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || jpe.c(cause);
    }

    public static ArrayList h(os3 os3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(os3Var.d);
        for (int i = 0; i < os3Var.d; i++) {
            ns3 ns3Var = os3Var.a[i];
            if ((ns3Var.a(uuid) || (a61.d.equals(uuid) && ns3Var.a(a61.c))) && (ns3Var.e != null || z)) {
                arrayList.add(ns3Var);
            }
        }
        return arrayList;
    }

    @Override // ws3
    public final void a() {
        j74 kpfVar;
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
                    kpfVar = new ot4(uuid);
                } catch (lfc unused) {
                    bld.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    kpfVar = new kpf((byte) 18);
                }
                this.G = kpfVar;
                kpfVar.m(new sed(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new lfc(e);
            } catch (Exception e2) {
                throw new lfc(e2);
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
    
        if (mt4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qs3 b(Looper looper, ts3 ts3Var, jq4 jq4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        os3 os3Var = jq4Var.x;
        int i = 0;
        zb3 zb3Var = null;
        if (os3Var == null) {
            int h = pj7.h(jq4Var.t);
            j74 j74Var = this.G;
            j74Var.getClass();
            if (j74Var.w() == 2) {
                HashSet hashSet = jw6.a;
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
            if (i != -1 && j74Var.w() != 1) {
                zb3 zb3Var2 = this.H;
                if (zb3Var2 == null) {
                    mr5 mr5Var = or5.b;
                    zb3 g = g(de9.e, true, null, z);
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
            arrayList = h(os3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ac3 ac3Var = new ac3("Media does not support uuid: " + this.a);
                bld.d("DefaultDrmSessionMgr", "DRM error", ac3Var);
                if (ts3Var != null) {
                    ts3Var.d(ac3Var);
                }
                return new a64(new ps3(6003, ac3Var));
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
            zb3Var.d(ts3Var);
            return zb3Var;
        }
        zb3 g2 = g(arrayList, false, ts3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // ws3
    public final qs3 c(ts3 ts3Var, jq4 jq4Var) {
        j(false);
        y1f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, ts3Var, jq4Var, true);
    }

    public final zb3 e(List list, boolean z, ts3 ts3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        j74 j74Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        yk8 yk8Var = this.M;
        yk8Var.getClass();
        zb3 zb3Var = new zb3(this.a, j74Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, yk8Var);
        zb3Var.d(ts3Var);
        if (this.w != -9223372036854775807L) {
            zb3Var.d(null);
        }
        return zb3Var;
    }

    @Override // ws3
    public final vs3 f(ts3 ts3Var, jq4 jq4Var) {
        y1f.p(this.F > 0);
        this.J.getClass();
        bc3 bc3Var = new bc3(this, ts3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new fw2(bc3Var, jq4Var, (byte) 25));
        return bc3Var;
    }

    public final zb3 g(List list, boolean z, ts3 ts3Var, boolean z2) {
        zb3 e = e(list, z, ts3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            afc it = as5.q(set).iterator();
            while (it.hasNext()) {
                ((qs3) it.next()).c(null);
            }
            e.c(ts3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, ts3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                afc it2 = as5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((bc3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    afc it3 = as5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((qs3) it3.next()).c(null);
                    }
                }
                e.c(ts3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, ts3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            j74 j74Var = this.G;
            j74Var.getClass();
            j74Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            bld.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            bld.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // ws3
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
        afc it = as5.q(this.y).iterator();
        while (it.hasNext()) {
            ((bc3) it.next()).release();
        }
        i();
    }

    @Override // ws3
    public final void w(Looper looper, yk8 yk8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                y1f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = yk8Var;
    }

    @Override // ws3
    public final int x(jq4 jq4Var) {
        j(false);
        j74 j74Var = this.G;
        j74Var.getClass();
        int w = j74Var.w();
        os3 os3Var = jq4Var.x;
        if (os3Var == null) {
            int h = pj7.h(jq4Var.t);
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
            if (h(os3Var, uuid, true).isEmpty()) {
                if (os3Var.d == 1 && os3Var.a[0].a(a61.c)) {
                    bld.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = os3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return w;
    }
}
