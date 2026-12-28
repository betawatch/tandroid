// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class lc1 extends ps3 implements jc1, rz2, tlf {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final uy2 d;
    public final hz2 e;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(lc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(lc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(lc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public lc1(int i, uy2 uy2Var) {
        super(i);
        this.d = uy2Var;
        this.e = uy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i9.a;
    }

    public static Object D(gv7 gv7Var, Object obj, int i, mx4 mx4Var) {
        if (obj instanceof ur2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (mx4Var != null || (gv7Var instanceof hc1)) {
            return new sr2(obj, gv7Var instanceof hc1 ? (hc1) gv7Var : null, mx4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(gv7 gv7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + gv7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, mx4 mx4Var) {
        B(obj, this.c, mx4Var);
    }

    public final void B(Object obj, int i, mx4 mx4Var) {
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof gv7)) {
                lc1 lc1Var2 = this;
                if (objectVolatile instanceof nc1) {
                    nc1 nc1Var = (nc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(nc1Var, nc1.c, 0, 1)) {
                        if (mx4Var != null) {
                            lc1Var2.k(mx4Var, nc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ua5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((gv7) objectVolatile, obj, i, mx4Var);
            while (true) {
                Unsafe unsafe2 = ny.a;
                lc1Var = this;
                if (unsafe2.compareAndSwapObject(lc1Var, n, objectVolatile, D)) {
                    if (!lc1Var.w()) {
                        lc1Var.n();
                    }
                    lc1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(lc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = lc1Var;
                }
            }
            this = lc1Var;
        }
    }

    public final void C(kz2 kz2Var) {
        uy2 uy2Var = this.d;
        ns3 ns3Var = uy2Var instanceof ns3 ? (ns3) uy2Var : null;
        B(j4f.a, (ns3Var != null ? ns3Var.d : null) == kz2Var ? 4 : this.c, null);
    }

    public final lv2 E(Object obj, mx4 mx4Var) {
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof gv7)) {
                return null;
            }
            Object D = D((gv7) objectVolatile, obj, this.c, mx4Var);
            while (true) {
                Unsafe unsafe2 = ny.a;
                lc1Var = this;
                if (unsafe2.compareAndSwapObject(lc1Var, n, objectVolatile, D)) {
                    boolean w = lc1Var.w();
                    lv2 lv2Var = r83.a;
                    if (!w) {
                        lc1Var.n();
                    }
                    return lv2Var;
                }
                if (unsafe2.getObjectVolatile(lc1Var, j) != objectVolatile) {
                    break;
                }
                this = lc1Var;
            }
            this = lc1Var;
        }
    }

    @Override // tlf
    public final void a(p7a p7aVar, int i) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                vce.b("invokeOnCancellation should be called at most once");
                return;
            }
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapInt(lc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                lc1Var.v(p7aVar);
                return;
            }
            this = lc1Var;
        }
    }

    @Override // jc1
    public final lv2 b(Object obj, mx4 mx4Var) {
        return E(obj, mx4Var);
    }

    @Override // ps3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof gv7) {
                vce.b("Not completed");
                return;
            }
            if (objectVolatile instanceof ur2) {
                return;
            }
            if (objectVolatile instanceof sr2) {
                sr2 sr2Var = (sr2) objectVolatile;
                if (sr2Var.e != null) {
                    vce.b("Must be called at most once");
                    return;
                }
                sr2 a = sr2.a(sr2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    lc1 lc1Var2 = this;
                    if (unsafe2.compareAndSwapObject(lc1Var2, n, objectVolatile, a)) {
                        hc1 hc1Var = sr2Var.b;
                        if (hc1Var != null) {
                            lc1Var2.j(hc1Var, cancellationException);
                        }
                        mx4 mx4Var = sr2Var.c;
                        if (mx4Var != null) {
                            lc1Var2.k(mx4Var, cancellationException, sr2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(lc1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        lc1Var = lc1Var2;
                        break;
                    }
                    this = lc1Var2;
                }
            } else {
                lc1 lc1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                sr2 sr2Var2 = new sr2(objectVolatile, (hc1) null, (mx4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    sr2 sr2Var3 = sr2Var2;
                    Unsafe unsafe3 = ny.a;
                    lc1Var = lc1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(lc1Var, n, objectVolatile, sr2Var3);
                    sr2Var2 = sr2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(lc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        lc1Var3 = lc1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = lc1Var;
        }
    }

    @Override // ps3
    public final uy2 d() {
        return this.d;
    }

    @Override // jc1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // ps3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // ps3
    public final Object g(Object obj) {
        return obj instanceof sr2 ? ((sr2) obj).a : obj;
    }

    @Override // rz2
    public final rz2 getCallerFrame() {
        uy2 uy2Var = this.d;
        if (uy2Var instanceof rz2) {
            return (rz2) uy2Var;
        }
        return null;
    }

    @Override // uy2
    public final hz2 getContext() {
        return this.e;
    }

    @Override // ps3
    public final Object i() {
        return r();
    }

    public final void j(hc1 hc1Var, Throwable th) {
        try {
            hc1Var.a(th);
        } catch (Throwable th2) {
            veh.a(this.e, new vr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(mx4 mx4Var, Throwable th, Object obj) {
        hz2 hz2Var = this.e;
        try {
            mx4Var.a(th, obj, hz2Var);
        } catch (Throwable th2) {
            veh.a(hz2Var, new vr2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(p7a p7aVar, Throwable th) {
        hz2 hz2Var = this.e;
        int intVolatile = ny.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            vce.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            p7aVar.h(intVolatile, hz2Var);
        } catch (Throwable th2) {
            veh.a(hz2Var, new vr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        lc1 lc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof gv7)) {
                return false;
            }
            nc1 nc1Var = new nc1(this, th, (objectVolatile instanceof hc1) || (objectVolatile instanceof p7a));
            while (true) {
                Unsafe unsafe2 = ny.a;
                lc1Var = this;
                if (unsafe2.compareAndSwapObject(lc1Var, n, objectVolatile, nc1Var)) {
                    gv7 gv7Var = (gv7) objectVolatile;
                    if (gv7Var instanceof hc1) {
                        lc1Var.j((hc1) objectVolatile, th);
                    } else if (gv7Var instanceof p7a) {
                        lc1Var.l((p7a) objectVolatile, th);
                    }
                    if (!lc1Var.w()) {
                        lc1Var.n();
                    }
                    lc1Var.o(lc1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(lc1Var, j) != objectVolatile) {
                    break;
                }
                this = lc1Var;
            }
            this = lc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ny.a;
        long j = h;
        ts3 ts3Var = (ts3) unsafe.getObjectVolatile(this, j);
        if (ts3Var == null) {
            return;
        }
        ts3Var.dispose();
        unsafe.putObjectVolatile(this, j, fv7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    vce.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                uy2 uy2Var = this.d;
                if (!z && (uy2Var instanceof ns3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        ns3 ns3Var = (ns3) uy2Var;
                        kz2 kz2Var = ns3Var.d;
                        hz2 context = ns3Var.e.getContext();
                        if (kz2Var.e(context)) {
                            kz2Var.d(context, this);
                            return;
                        }
                        f84 a = eme.a();
                        if (a.c >= 4294967296L) {
                            vt vtVar = a.e;
                            if (vtVar == null) {
                                vtVar = new vt();
                                a.e = vtVar;
                            }
                            vtVar.addLast(this);
                            return;
                        }
                        a.j(true);
                        try {
                            vhh.a(this, uy2Var, true);
                            do {
                            } while (a.m());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                vhh.a(this, uy2Var, z);
                return;
            }
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapInt(lc1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = lc1Var;
            }
        }
    }

    public Throwable p(v26 v26Var) {
        return v26Var.getCancellationException();
    }

    public final Object q() {
        h26 h26Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    vce.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof ur2) {
                    throw ((ur2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (h26Var = (h26) this.e.get(gn7.b)) == null || h26Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = h26Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapInt(lc1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((ts3) unsafe.getObjectVolatile(lc1Var, h)) == null) {
                    lc1Var.t();
                }
                if (w) {
                    lc1Var.z();
                }
                return qz2.a;
            }
            this = lc1Var;
        }
    }

    public final Object r() {
        return ny.a.getObjectVolatile(this, n);
    }

    @Override // uy2
    public final void resumeWith(Object obj) {
        Throwable a = jm9.a(obj);
        if (a != null) {
            obj = new ur2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        ts3 t = t();
        if (t == null || (r() instanceof gv7)) {
            return;
        }
        t.dispose();
        ny.a.putObjectVolatile(this, h, fv7.a);
    }

    public final ts3 t() {
        h26 h26Var = (h26) this.e.get(gn7.b);
        if (h26Var == null) {
            return null;
        }
        ts3 c = tph.c(h26Var, true, new qi2(this));
        while (true) {
            Unsafe unsafe = ny.a;
            long j = h;
            lc1 lc1Var = this;
            if (unsafe.compareAndSwapObject(lc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(lc1Var, j) != null) {
                break;
            }
            this = lc1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(lb3.b(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof gv7 ? "Active" : r instanceof nc1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(lb3.a(this));
        return sb.toString();
    }

    public final void u(ww4 ww4Var) {
        v(new gc1(ww4Var, (byte) 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bf, code lost:
    
        x(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c2, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(gv7 gv7Var) {
        gv7 gv7Var2;
        lc1 lc1Var;
        lc1 lc1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof i9) {
                while (true) {
                    Unsafe unsafe3 = ny.a;
                    lc1 lc1Var3 = this;
                    gv7 gv7Var3 = gv7Var;
                    lc1Var = lc1Var3;
                    gv7Var2 = gv7Var3;
                    if (!unsafe3.compareAndSwapObject(lc1Var3, n, objectVolatile, gv7Var3)) {
                        if (unsafe3.getObjectVolatile(lc1Var, j) != objectVolatile) {
                            break;
                        }
                        this = lc1Var;
                        gv7Var = gv7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                gv7Var2 = gv7Var;
                lc1Var = this;
                if ((objectVolatile instanceof hc1) || (objectVolatile instanceof p7a)) {
                    break;
                }
                if (objectVolatile instanceof ur2) {
                    ur2 ur2Var = (ur2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ur2Var, ur2.b, 0, 1)) {
                        x(gv7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof nc1) {
                        Throwable th = ur2Var.a;
                        if (gv7Var2 instanceof hc1) {
                            lc1Var.j((hc1) gv7Var2, th);
                            return;
                        } else {
                            lc1Var.l((p7a) gv7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof sr2) {
                    sr2 sr2Var = (sr2) objectVolatile;
                    if (sr2Var.b != null) {
                        x(gv7Var2, objectVolatile);
                        throw null;
                    }
                    if (gv7Var2 instanceof p7a) {
                        return;
                    }
                    hc1 hc1Var = (hc1) gv7Var2;
                    Throwable th2 = sr2Var.e;
                    if (th2 != null) {
                        lc1Var.j(hc1Var, th2);
                        return;
                    }
                    sr2 a = sr2.a(sr2Var, hc1Var, null, 29);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(lc1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(lc1Var, j) == objectVolatile);
                } else {
                    if (gv7Var2 instanceof p7a) {
                        return;
                    }
                    sr2 sr2Var2 = new sr2(objectVolatile, (hc1) gv7Var2, (mx4) null, (CancellationException) null, 28);
                    while (true) {
                        sr2 sr2Var3 = sr2Var2;
                        Unsafe unsafe4 = ny.a;
                        lc1Var2 = lc1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(lc1Var2, n, objectVolatile, sr2Var3);
                        sr2Var2 = sr2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(lc1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            lc1Var = lc1Var2;
                        }
                    }
                    this = lc1Var2;
                    gv7Var = gv7Var2;
                }
            }
            lc1Var2 = lc1Var;
            this = lc1Var2;
            gv7Var = gv7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ny.a.getObjectVolatile((ns3) this.d, ns3.n) != null;
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        r9.n();
        r9.m(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z() {
        lc1 lc1Var;
        Unsafe unsafe;
        uy2 uy2Var = this.d;
        Throwable th = null;
        ns3 ns3Var = uy2Var instanceof ns3 ? (ns3) uy2Var : null;
        if (ns3Var == null) {
            return;
        }
        long j = ns3.n;
        loop0: while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(ns3Var, j);
            lv2 lv2Var = l1g.b;
            if (objectVolatile != lv2Var) {
                lc1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ua5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(ns3Var, ns3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ns3Var, j) == objectVolatile);
                ji6.l("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                lc1 lc1Var2 = this;
                lc1Var = lc1Var2;
                if (unsafe2.compareAndSwapObject(ns3Var, ns3.n, lv2Var, lc1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(ns3Var, j) != lv2Var) {
                    break;
                } else {
                    this = lc1Var;
                }
            }
            this = lc1Var;
        }
    }
}
