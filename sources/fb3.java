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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fb3 implements zr3 {
    public final Set E;
    public int F;
    public m64 G;
    public cb3 H;
    public cb3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public ki8 M;
    public volatile d1 N;
    public final UUID a;
    public final uj4 b;
    public final si4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final uy6 n;
    public final w9f r;
    public final wj6 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public fb3(UUID uuid, si4 si4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, w9f w9fVar) {
        uuid.getClass();
        yye.e("Use C.CLEARKEY_UUID instead", !p51.c.equals(uuid));
        this.a = uuid;
        this.b = ns4.d;
        this.c = si4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = w9fVar;
        this.n = new uy6((byte) 19);
        this.s = new wj6(this, (byte) 25);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(cb3 cb3Var) {
        cb3Var.p();
        if (cb3Var.p != 1) {
            return false;
        }
        sr3 g = cb3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || fme.c(cause);
    }

    public static ArrayList h(rr3 rr3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(rr3Var.d);
        for (int i = 0; i < rr3Var.d; i++) {
            qr3 qr3Var = rr3Var.a[i];
            if ((qr3Var.a(uuid) || (p51.d.equals(uuid) && qr3Var.a(p51.c))) && (qr3Var.e != null || z)) {
                arrayList.add(qr3Var);
            }
        }
        return arrayList;
    }

    @Override // zr3
    public final void a() {
        m64 pmfVar;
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
                    pmfVar = new ns4(uuid);
                } catch (xcc unused) {
                    bid.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    pmfVar = new pmf((byte) 18);
                }
                this.G = pmfVar;
                pmfVar.m(new t05(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new xcc(e);
            } catch (Exception e2) {
                throw new xcc(e2);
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
            ((cb3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (ls4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tr3 b(Looper looper, wr3 wr3Var, ip4 ip4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        rr3 rr3Var = ip4Var.x;
        int i = 0;
        cb3 cb3Var = null;
        if (rr3Var == null) {
            int h = lh7.h(ip4Var.t);
            m64 m64Var = this.G;
            m64Var.getClass();
            if (m64Var.v() == 2) {
                HashSet hashSet = ku6.a;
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
            if (i != -1 && m64Var.v() != 1) {
                cb3 cb3Var2 = this.H;
                if (cb3Var2 == null) {
                    mp5 mp5Var = op5.b;
                    cb3 g = g(rb9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    cb3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(rr3Var, this.a, false);
            if (arrayList.isEmpty()) {
                db3 db3Var = new db3("Media does not support uuid: " + this.a);
                bid.d("DefaultDrmSessionMgr", "DRM error", db3Var);
                if (wr3Var != null) {
                    wr3Var.d(db3Var);
                }
                return new c54(new sr3(6003, db3Var));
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
                cb3 cb3Var3 = (cb3) obj;
                if (Objects.equals(cb3Var3.a, arrayList)) {
                    cb3Var = cb3Var3;
                    break;
                }
            }
        } else {
            cb3Var = this.I;
        }
        if (cb3Var != null) {
            cb3Var.d(wr3Var);
            return cb3Var;
        }
        cb3 g2 = g(arrayList, false, wr3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // zr3
    public final tr3 c(wr3 wr3Var, ip4 ip4Var) {
        j(false);
        yye.p(this.F > 0);
        this.J.getClass();
        return b(this.J, wr3Var, ip4Var, true);
    }

    public final cb3 e(List list, boolean z, wr3 wr3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        m64 m64Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        ki8 ki8Var = this.M;
        ki8Var.getClass();
        cb3 cb3Var = new cb3(this.a, m64Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, ki8Var);
        cb3Var.d(wr3Var);
        if (this.w != -9223372036854775807L) {
            cb3Var.d(null);
        }
        return cb3Var;
    }

    @Override // zr3
    public final yr3 f(wr3 wr3Var, ip4 ip4Var) {
        yye.p(this.F > 0);
        this.J.getClass();
        eb3 eb3Var = new eb3(this, wr3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new kv2(eb3Var, ip4Var, (byte) 26));
        return eb3Var;
    }

    public final cb3 g(List list, boolean z, wr3 wr3Var, boolean z2) {
        cb3 e = e(list, z, wr3Var);
        boolean d = d(e);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            mcc it = aq5.q(set).iterator();
            while (it.hasNext()) {
                ((tr3) it.next()).c(null);
            }
            e.c(wr3Var);
            if (i != -9223372036854775807L) {
                e.c(null);
            }
            e = e(list, z, wr3Var);
        }
        if (d(e) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                mcc it2 = aq5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((eb3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    mcc it3 = aq5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((tr3) it3.next()).c(null);
                    }
                }
                e.c(wr3Var);
                if (i != -9223372036854775807L) {
                    e.c(null);
                }
                return e(list, z, wr3Var);
            }
        }
        return e;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            m64 m64Var = this.G;
            m64Var.getClass();
            m64Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            bid.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            bid.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // zr3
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
                ((cb3) arrayList.get(i2)).c(null);
            }
        }
        mcc it = aq5.q(this.y).iterator();
        while (it.hasNext()) {
            ((eb3) it.next()).release();
        }
        i();
    }

    @Override // zr3
    public final void w(Looper looper, ki8 ki8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                yye.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = ki8Var;
    }

    @Override // zr3
    public final int x(ip4 ip4Var) {
        j(false);
        m64 m64Var = this.G;
        m64Var.getClass();
        int v = m64Var.v();
        rr3 rr3Var = ip4Var.x;
        if (rr3Var == null) {
            int h = lh7.h(ip4Var.t);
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
            if (h(rr3Var, uuid, true).isEmpty()) {
                if (rr3Var.d == 1 && rr3Var.a[0].a(p51.c)) {
                    bid.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = rr3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return v;
    }
}
