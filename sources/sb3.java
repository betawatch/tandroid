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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sb3 implements pt3 {
    public final Set H;
    public int I;
    public m74 J;
    public ob3 K;
    public ob3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public sl8 P;
    public volatile c1 Q;
    public final UUID a;
    public final tk4 b;
    public final gk4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final e17 n;
    public final rfi r;
    public final tm6 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sb3(UUID uuid, gk4 gk4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, rfi rfiVar) {
        uuid.getClass();
        a7i.e("Use C.CLEARKEY_UUID instead", !w61.c.equals(uuid));
        this.a = uuid;
        this.b = cu4.d;
        this.c = gk4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = rfiVar;
        this.n = new e17((byte) 26);
        this.s = new tm6(this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(ob3 ob3Var) {
        ob3Var.p();
        if (ob3Var.p != 1) {
            return false;
        }
        it3 g = ob3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || ivh.c(cause);
    }

    public static ArrayList h(ht3 ht3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ht3Var.d);
        for (int i = 0; i < ht3Var.d; i++) {
            gt3 gt3Var = ht3Var.a[i];
            if ((gt3Var.a(uuid) || (w61.d.equals(uuid) && gt3Var.a(w61.c))) && (gt3Var.e != null || z)) {
                arrayList.add(gt3Var);
            }
        }
        return arrayList;
    }

    @Override // pt3
    public final void a() {
        m74 hsiVar;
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
                    hsiVar = new cu4(uuid);
                } catch (hhf unused) {
                    log.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    hsiVar = new hsi((byte) 19);
                }
                this.J = hsiVar;
                hsiVar.V(new b93(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new hhf(e);
            } catch (Exception e2) {
                throw new hhf(e2);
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
            ((ob3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    @Override // pt3
    public final jt3 b(mt3 mt3Var, qq4 qq4Var) {
        j(false);
        a7i.q(this.I > 0);
        this.M.getClass();
        return c(this.M, mt3Var, qq4Var, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (au4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jt3 c(Looper looper, mt3 mt3Var, qq4 qq4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        ht3 ht3Var = qq4Var.x;
        int i = 0;
        ob3 ob3Var = null;
        if (ht3Var == null) {
            int h = rj7.h(qq4Var.t);
            m74 m74Var = this.J;
            m74Var.getClass();
            if (m74Var.I0() == 2) {
                HashSet hashSet = xw6.a;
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
            if (i != -1 && m74Var.I0() != 1) {
                ob3 ob3Var2 = this.K;
                if (ob3Var2 == null) {
                    mp4 mp4Var = vr5.b;
                    ob3 g = g(wd9.e, true, null, z);
                    this.x.add(g);
                    this.K = g;
                } else {
                    ob3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = h(ht3Var, this.a, false);
            if (arrayList.isEmpty()) {
                pb3 pb3Var = new pb3("Media does not support uuid: " + this.a);
                log.e("DefaultDrmSessionMgr", "DRM error", pb3Var);
                if (mt3Var != null) {
                    mt3Var.d(pb3Var);
                }
                return new z54(new it3(6003, pb3Var));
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
                ob3 ob3Var3 = (ob3) obj;
                if (Objects.equals(ob3Var3.a, arrayList)) {
                    ob3Var = ob3Var3;
                    break;
                }
            }
        } else {
            ob3Var = this.L;
        }
        if (ob3Var != null) {
            ob3Var.d(mt3Var);
            return ob3Var;
        }
        ob3 g2 = g(arrayList, false, mt3Var, z);
        if (!this.e) {
            this.L = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // pt3
    public final ot3 e(mt3 mt3Var, qq4 qq4Var) {
        a7i.q(this.I > 0);
        this.M.getClass();
        rb3 rb3Var = new rb3(this, mt3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new kv2(rb3Var, qq4Var, (byte) 26));
        return rb3Var;
    }

    public final ob3 f(List list, boolean z, mt3 mt3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        m74 m74Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        sl8 sl8Var = this.P;
        sl8Var.getClass();
        ob3 ob3Var = new ob3(this.a, m74Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, sl8Var);
        ob3Var.d(mt3Var);
        if (this.w != -9223372036854775807L) {
            ob3Var.d(null);
        }
        return ob3Var;
    }

    public final ob3 g(List list, boolean z, mt3 mt3Var, boolean z2) {
        ob3 f = f(list, z, mt3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.H;
        if (d && !set.isEmpty()) {
            vgf it = hs5.q(set).iterator();
            while (it.hasNext()) {
                ((jt3) it.next()).c(null);
            }
            f.c(mt3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, mt3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                vgf it2 = hs5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((rb3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    vgf it3 = hs5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((jt3) it3.next()).c(null);
                    }
                }
                f.c(mt3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, mt3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            m74 m74Var = this.J;
            m74Var.getClass();
            m74Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            log.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            log.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // pt3
    public final void r(Looper looper, sl8 sl8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                a7i.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = sl8Var;
    }

    @Override // pt3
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
                ((ob3) arrayList.get(i2)).c(null);
            }
        }
        vgf it = hs5.q(this.y).iterator();
        while (it.hasNext()) {
            ((rb3) it.next()).release();
        }
        i();
    }

    @Override // pt3
    public final int z(qq4 qq4Var) {
        j(false);
        m74 m74Var = this.J;
        m74Var.getClass();
        int I0 = m74Var.I0();
        ht3 ht3Var = qq4Var.x;
        if (ht3Var == null) {
            int h = rj7.h(qq4Var.t);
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
            if (h(ht3Var, uuid, true).isEmpty()) {
                if (ht3Var.d == 1 && ht3Var.a[0].a(w61.c)) {
                    log.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ht3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return I0;
    }
}
