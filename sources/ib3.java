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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ib3 implements cs3 {
    public final Set E;
    public int F;
    public o64 G;
    public fb3 H;
    public fb3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public sj8 M;
    public volatile d1 N;
    public final UUID a;
    public final oj4 b;
    public final zi4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final vz6 n;
    public final obf r;
    public final al6 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public ib3(UUID uuid, zi4 zi4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, obf obfVar) {
        uuid.getClass();
        u0f.e("Use C.CLEARKEY_UUID instead", !p51.c.equals(uuid));
        this.a = uuid;
        this.b = ss4.d;
        this.c = zi4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = obfVar;
        this.n = new vz6((byte) 19);
        this.s = new al6(this, (byte) 24);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(fb3 fb3Var) {
        fb3Var.p();
        if (fb3Var.p != 1) {
            return false;
        }
        vr3 g = fb3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || coe.c(cause);
    }

    public static ArrayList h(ur3 ur3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ur3Var.d);
        for (int i = 0; i < ur3Var.d; i++) {
            tr3 tr3Var = ur3Var.a[i];
            if ((tr3Var.a(uuid) || (p51.d.equals(uuid) && tr3Var.a(p51.c))) && (tr3Var.e != null || z)) {
                arrayList.add(tr3Var);
            }
        }
        return arrayList;
    }

    @Override // cs3
    public final void a() {
        o64 hofVar;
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
                    hofVar = new ss4(uuid);
                } catch (eec unused) {
                    xjd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    hofVar = new hof((byte) 18);
                }
                this.G = hofVar;
                hofVar.m(new o15(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new eec(e);
            } catch (Exception e2) {
                throw new eec(e2);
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
            ((fb3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (qs4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wr3 b(Looper looper, zr3 zr3Var, np4 np4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        ur3 ur3Var = np4Var.x;
        int i = 0;
        fb3 fb3Var = null;
        if (ur3Var == null) {
            int h = oi7.h(np4Var.t);
            o64 o64Var = this.G;
            o64Var.getClass();
            if (o64Var.t() == 2) {
                HashSet hashSet = mv6.a;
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
            if (i != -1 && o64Var.t() != 1) {
                fb3 fb3Var2 = this.H;
                if (fb3Var2 == null) {
                    qq5 qq5Var = sq5.b;
                    fb3 g = g(yc9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    fb3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(ur3Var, this.a, false);
            if (arrayList.isEmpty()) {
                gb3 gb3Var = new gb3("Media does not support uuid: " + this.a);
                xjd.d("DefaultDrmSessionMgr", "DRM error", gb3Var);
                if (zr3Var != null) {
                    zr3Var.d(gb3Var);
                }
                return new f54(new vr3(6003, gb3Var));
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
                fb3 fb3Var3 = (fb3) obj;
                if (Objects.equals(fb3Var3.a, arrayList)) {
                    fb3Var = fb3Var3;
                    break;
                }
            }
        } else {
            fb3Var = this.I;
        }
        if (fb3Var != null) {
            fb3Var.d(zr3Var);
            return fb3Var;
        }
        fb3 g2 = g(arrayList, false, zr3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // cs3
    public final wr3 c(zr3 zr3Var, np4 np4Var) {
        j(false);
        u0f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, zr3Var, np4Var, true);
    }

    public final fb3 e(List list, boolean z, zr3 zr3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        o64 o64Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        sj8 sj8Var = this.M;
        sj8Var.getClass();
        fb3 fb3Var = new fb3(this.a, o64Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, sj8Var);
        fb3Var.d(zr3Var);
        if (this.w != -9223372036854775807L) {
            fb3Var.d(null);
        }
        return fb3Var;
    }

    @Override // cs3
    public final bs3 f(zr3 zr3Var, np4 np4Var) {
        u0f.p(this.F > 0);
        this.J.getClass();
        hb3 hb3Var = new hb3(this, zr3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new mv2(hb3Var, np4Var, (byte) 26));
        return hb3Var;
    }

    public final fb3 g(List list, boolean z, zr3 zr3Var, boolean z2) {
        fb3 e = e(list, z, zr3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            tdc it = er5.q(set).iterator();
            while (it.hasNext()) {
                ((wr3) it.next()).c(null);
            }
            e.c(zr3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, zr3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                tdc it2 = er5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((hb3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    tdc it3 = er5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((wr3) it3.next()).c(null);
                    }
                }
                e.c(zr3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, zr3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            o64 o64Var = this.G;
            o64Var.getClass();
            o64Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            xjd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            xjd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // cs3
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
                ((fb3) arrayList.get(i2)).c(null);
            }
        }
        tdc it = er5.q(this.y).iterator();
        while (it.hasNext()) {
            ((hb3) it.next()).release();
        }
        i();
    }

    @Override // cs3
    public final void s(Looper looper, sj8 sj8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                u0f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = sj8Var;
    }

    @Override // cs3
    public final int x(np4 np4Var) {
        j(false);
        o64 o64Var = this.G;
        o64Var.getClass();
        int t = o64Var.t();
        ur3 ur3Var = np4Var.x;
        if (ur3Var == null) {
            int h = oi7.h(np4Var.t);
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
            if (h(ur3Var, uuid, true).isEmpty()) {
                if (ur3Var.d == 1 && ur3Var.a[0].a(p51.c)) {
                    xjd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ur3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return t;
    }
}
