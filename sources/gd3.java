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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gd3 implements au3 {
    public final Set E;
    public int F;
    public m84 G;
    public cd3 H;
    public cd3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public jo8 M;
    public volatile d1 N;
    public final UUID a;
    public final ul4 b;
    public final hl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final jj2 n;
    public final egf r;
    public final fid s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public gd3(UUID uuid, hl4 hl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, egf egfVar) {
        uuid.getClass();
        p5f.e("Use C.CLEARKEY_UUID instead", !x61.c.equals(uuid));
        this.a = uuid;
        this.b = av4.d;
        this.c = hl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = egfVar;
        this.n = new jj2((byte) 20);
        this.s = new fid(this, (byte) 28);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(cd3 cd3Var) {
        cd3Var.p();
        if (cd3Var.p != 1) {
            return false;
        }
        tt3 g = cd3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || vse.c(cause);
    }

    public static ArrayList i(st3 st3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(st3Var.d);
        for (int i = 0; i < st3Var.d; i++) {
            rt3 rt3Var = st3Var.a[i];
            if ((rt3Var.a(uuid) || (x61.d.equals(uuid) && rt3Var.a(x61.c))) && (rt3Var.e != null || z)) {
                arrayList.add(rt3Var);
            }
        }
        return arrayList;
    }

    @Override // au3
    public final void a() {
        m84 xsfVar;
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
                    xsfVar = new av4(uuid);
                } catch (wic unused) {
                    ood.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    xsfVar = new xsf((byte) 18);
                }
                this.G = xsfVar;
                xsfVar.f(new oo6(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new wic(e);
            } catch (Exception e2) {
                throw new wic(e2);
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
            ((cd3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (yu4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ut3 b(Looper looper, xt3 xt3Var, ur4 ur4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        st3 st3Var = ur4Var.x;
        int i = 0;
        cd3 cd3Var = null;
        if (st3Var == null) {
            int h = gm7.h(ur4Var.t);
            m84 m84Var = this.G;
            m84Var.getClass();
            if (m84Var.t() == 2) {
                HashSet hashSet = zy6.a;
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
            if (i != -1 && m84Var.t() != 1) {
                cd3 cd3Var2 = this.H;
                if (cd3Var2 == null) {
                    au5 au5Var = cu5.b;
                    cd3 g = g(mh9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    cd3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = i(st3Var, this.a, false);
            if (arrayList.isEmpty()) {
                dd3 dd3Var = new dd3("Media does not support uuid: " + this.a);
                ood.d("DefaultDrmSessionMgr", "DRM error", dd3Var);
                if (xt3Var != null) {
                    xt3Var.d(dd3Var);
                }
                return new d74(new tt3(6003, dd3Var));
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
                cd3 cd3Var3 = (cd3) obj;
                if (Objects.equals(cd3Var3.a, arrayList)) {
                    cd3Var = cd3Var3;
                    break;
                }
            }
        } else {
            cd3Var = this.I;
        }
        if (cd3Var != null) {
            cd3Var.d(xt3Var);
            return cd3Var;
        }
        cd3 g2 = g(arrayList, false, xt3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // au3
    public final ut3 c(xt3 xt3Var, ur4 ur4Var) {
        k(false);
        p5f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, xt3Var, ur4Var, true);
    }

    @Override // au3
    public final zt3 e(xt3 xt3Var, ur4 ur4Var) {
        p5f.p(this.F > 0);
        this.J.getClass();
        fd3 fd3Var = new fd3(this, xt3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ix2(fd3Var, ur4Var, (byte) 26));
        return fd3Var;
    }

    public final cd3 f(List list, boolean z, xt3 xt3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        m84 m84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        jo8 jo8Var = this.M;
        jo8Var.getClass();
        cd3 cd3Var = new cd3(this.a, m84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, jo8Var);
        cd3Var.d(xt3Var);
        if (this.w != -9223372036854775807L) {
            cd3Var.d(null);
        }
        return cd3Var;
    }

    public final cd3 g(List list, boolean z, xt3 xt3Var, boolean z2) {
        cd3 f = f(list, z, xt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            lic it = ou5.q(set).iterator();
            while (it.hasNext()) {
                ((ut3) it.next()).c(null);
            }
            f.c(xt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, xt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                lic it2 = ou5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((fd3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    lic it3 = ou5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((ut3) it3.next()).c(null);
                    }
                }
                f.c(xt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, xt3Var);
            }
        }
        return f;
    }

    @Override // au3
    public final void h(Looper looper, jo8 jo8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                p5f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = jo8Var;
    }

    public final void j() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            m84 m84Var = this.G;
            m84Var.getClass();
            m84Var.release();
            this.G = null;
        }
    }

    public final void k(boolean z) {
        if (z && this.J == null) {
            ood.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            ood.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // au3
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
                ((cd3) arrayList.get(i2)).c(null);
            }
        }
        lic it = ou5.q(this.y).iterator();
        while (it.hasNext()) {
            ((fd3) it.next()).release();
        }
        j();
    }

    @Override // au3
    public final int x(ur4 ur4Var) {
        k(false);
        m84 m84Var = this.G;
        m84Var.getClass();
        int t = m84Var.t();
        st3 st3Var = ur4Var.x;
        if (st3Var == null) {
            int h = gm7.h(ur4Var.t);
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
            if (i(st3Var, uuid, true).isEmpty()) {
                if (st3Var.d == 1 && st3Var.a[0].a(x61.c)) {
                    ood.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = st3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
