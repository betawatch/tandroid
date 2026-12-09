// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class gc1 extends kr3 implements ec1, d03, hxc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final gz2 d;
    public final tz2 e;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public gc1(int i, gz2 gz2Var) {
        super(i);
        this.d = gz2Var;
        this.e = gz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = j9.a;
    }

    public static Object D(mu7 mu7Var, Object obj, int i, vv4 vv4Var) {
        if (obj instanceof yr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (vv4Var != null || (mu7Var instanceof cc1)) {
            return new wr2(obj, mu7Var instanceof cc1 ? (cc1) mu7Var : null, vv4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(mu7 mu7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + mu7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, vv4 vv4Var) {
        B(obj, this.c, vv4Var);
    }

    public final void B(Object obj, int i, vv4 vv4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mu7)) {
                gc1 gc1Var2 = this;
                if (objectVolatile instanceof ic1) {
                    ic1 ic1Var = (ic1) objectVolatile;
                    if (unsafe.compareAndSwapInt(ic1Var, ic1.c, 0, 1)) {
                        if (vv4Var != null) {
                            gc1Var2.k(vv4Var, ic1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                pb5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((mu7) objectVolatile, obj, i, vv4Var);
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                    if (!gc1Var.w()) {
                        gc1Var.n();
                    }
                    gc1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = gc1Var;
                }
            }
            this = gc1Var;
        }
    }

    public final void C(wz2 wz2Var) {
        gz2 gz2Var = this.d;
        ir3 ir3Var = gz2Var instanceof ir3 ? (ir3) gz2Var : null;
        B(whc.a, (ir3Var != null ? ir3Var.d : null) == wz2Var ? 4 : this.c, null);
    }

    public final sv2 E(Object obj, vv4 vv4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mu7)) {
                return null;
            }
            Object D = D((mu7) objectVolatile, obj, this.c, vv4Var);
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                    boolean w = gc1Var.w();
                    sv2 sv2Var = w73.a;
                    if (!w) {
                        gc1Var.n();
                    }
                    return sv2Var;
                }
                if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                    break;
                }
                this = gc1Var;
            }
            this = gc1Var;
        }
    }

    @Override // hxc
    public final void a(e7a e7aVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                bqb.d("invokeOnCancellation should be called at most once");
                return;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                gc1Var.v(e7aVar);
                return;
            }
            this = gc1Var;
        }
    }

    @Override // ec1
    public final sv2 b(Object obj, vv4 vv4Var) {
        return E(obj, vv4Var);
    }

    @Override // kr3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mu7) {
                bqb.d("Not completed");
                return;
            }
            if (objectVolatile instanceof yr2) {
                return;
            }
            if (objectVolatile instanceof wr2) {
                wr2 wr2Var = (wr2) objectVolatile;
                if (wr2Var.e != null) {
                    bqb.d("Must be called at most once");
                    return;
                }
                wr2 a = wr2.a(wr2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    gc1 gc1Var2 = this;
                    if (unsafe2.compareAndSwapObject(gc1Var2, n, objectVolatile, a)) {
                        cc1 cc1Var = wr2Var.b;
                        if (cc1Var != null) {
                            gc1Var2.j(cc1Var, cancellationException);
                        }
                        vv4 vv4Var = wr2Var.c;
                        if (vv4Var != null) {
                            gc1Var2.k(vv4Var, cancellationException, wr2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(gc1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        gc1Var = gc1Var2;
                        break;
                    }
                    this = gc1Var2;
                }
            } else {
                gc1 gc1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                wr2 wr2Var2 = new wr2(objectVolatile, (cc1) null, (vv4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    wr2 wr2Var3 = wr2Var2;
                    Unsafe unsafe3 = cy.a;
                    gc1Var = gc1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(gc1Var, n, objectVolatile, wr2Var3);
                    wr2Var2 = wr2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(gc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        gc1Var3 = gc1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = gc1Var;
        }
    }

    @Override // kr3
    public final gz2 d() {
        return this.d;
    }

    @Override // ec1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // kr3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // kr3
    public final Object g(Object obj) {
        return obj instanceof wr2 ? ((wr2) obj).a : obj;
    }

    @Override // d03
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.d;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    @Override // gz2
    public final tz2 getContext() {
        return this.e;
    }

    @Override // kr3
    public final Object i() {
        return r();
    }

    public final void j(cc1 cc1Var, Throwable th) {
        try {
            cc1Var.a(th);
        } catch (Throwable th2) {
            nne.a(this.e, new zr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(vv4 vv4Var, Throwable th, Object obj) {
        tz2 tz2Var = this.e;
        try {
            vv4Var.a(th, obj, tz2Var);
        } catch (Throwable th2) {
            nne.a(tz2Var, new zr2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(e7a e7aVar, Throwable th) {
        tz2 tz2Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            bqb.d("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            e7aVar.h(intVolatile, tz2Var);
        } catch (Throwable th2) {
            nne.a(tz2Var, new zr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mu7)) {
                return false;
            }
            ic1 ic1Var = new ic1(this, th, (objectVolatile instanceof cc1) || (objectVolatile instanceof e7a));
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, ic1Var)) {
                    mu7 mu7Var = (mu7) objectVolatile;
                    if (mu7Var instanceof cc1) {
                        gc1Var.j((cc1) objectVolatile, th);
                    } else if (mu7Var instanceof e7a) {
                        gc1Var.l((e7a) objectVolatile, th);
                    }
                    if (!gc1Var.w()) {
                        gc1Var.n();
                    }
                    gc1Var.o(gc1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                    break;
                }
                this = gc1Var;
            }
            this = gc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cy.a;
        long j = h;
        or3 or3Var = (or3) unsafe.getObjectVolatile(this, j);
        if (or3Var == null) {
            return;
        }
        or3Var.dispose();
        unsafe.putObjectVolatile(this, j, lu7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    bqb.d("Already resumed");
                    return;
                }
                boolean z = i == 4;
                gz2 gz2Var = this.d;
                if (!z && (gz2Var instanceof ir3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        ir3 ir3Var = (ir3) gz2Var;
                        wz2 wz2Var = ir3Var.d;
                        tz2 context = ir3Var.e.getContext();
                        if (wz2Var.d(context)) {
                            wz2Var.c(context, this);
                            return;
                        }
                        i74 a = rzb.a();
                        if (a.c >= 4294967296L) {
                            jt jtVar = a.e;
                            if (jtVar == null) {
                                jtVar = new jt();
                                a.e = jtVar;
                            }
                            jtVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            gse.a(this, gz2Var, true);
                            do {
                            } while (a.i());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                gse.a(this, gz2Var, z);
                return;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = gc1Var;
            }
        }
    }

    public Throwable p(j16 j16Var) {
        return j16Var.getCancellationException();
    }

    public final Object q() {
        v06 v06Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    bqb.d("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof yr2) {
                    throw ((yr2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (v06Var = (v06) this.e.get(dl5.c)) == null || v06Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = v06Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((or3) unsafe.getObjectVolatile(gc1Var, h)) == null) {
                    gc1Var.t();
                }
                if (w) {
                    gc1Var.z();
                }
                return c03.a;
            }
            this = gc1Var;
        }
    }

    public final Object r() {
        return cy.a.getObjectVolatile(this, n);
    }

    @Override // gz2
    public final void resumeWith(Object obj) {
        Throwable a = dm9.a(obj);
        if (a != null) {
            obj = new yr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        or3 t = t();
        if (t == null || (r() instanceof mu7)) {
            return;
        }
        t.dispose();
        cy.a.putObjectVolatile(this, h, lu7.a);
    }

    public final or3 t() {
        v06 v06Var = (v06) this.e.get(dl5.c);
        if (v06Var == null) {
            return null;
        }
        or3 c = wze.c(v06Var, true, new ui2(this));
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapObject(gc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(gc1Var, j) != null) {
                break;
            }
            this = gc1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ub3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof mu7 ? "Active" : r instanceof ic1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(ub3.a(this));
        return sb.toString();
    }

    public final void u(fv4 fv4Var) {
        v(new bc1(fv4Var, (byte) 1));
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
    public final void v(mu7 mu7Var) {
        mu7 mu7Var2;
        gc1 gc1Var;
        gc1 gc1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof j9) {
                while (true) {
                    Unsafe unsafe3 = cy.a;
                    gc1 gc1Var3 = this;
                    mu7 mu7Var3 = mu7Var;
                    gc1Var = gc1Var3;
                    mu7Var2 = mu7Var3;
                    if (!unsafe3.compareAndSwapObject(gc1Var3, n, objectVolatile, mu7Var3)) {
                        if (unsafe3.getObjectVolatile(gc1Var, j) != objectVolatile) {
                            break;
                        }
                        this = gc1Var;
                        mu7Var = mu7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                mu7Var2 = mu7Var;
                gc1Var = this;
                if ((objectVolatile instanceof cc1) || (objectVolatile instanceof e7a)) {
                    break;
                }
                if (objectVolatile instanceof yr2) {
                    yr2 yr2Var = (yr2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(yr2Var, yr2.b, 0, 1)) {
                        x(mu7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof ic1) {
                        Throwable th = yr2Var.a;
                        if (mu7Var2 instanceof cc1) {
                            gc1Var.j((cc1) mu7Var2, th);
                            return;
                        } else {
                            gc1Var.l((e7a) mu7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof wr2) {
                    wr2 wr2Var = (wr2) objectVolatile;
                    if (wr2Var.b != null) {
                        x(mu7Var2, objectVolatile);
                        throw null;
                    }
                    if (mu7Var2 instanceof e7a) {
                        return;
                    }
                    cc1 cc1Var = (cc1) mu7Var2;
                    Throwable th2 = wr2Var.e;
                    if (th2 != null) {
                        gc1Var.j(cc1Var, th2);
                        return;
                    }
                    wr2 a = wr2.a(wr2Var, cc1Var, null, 29);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(gc1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(gc1Var, j) == objectVolatile);
                } else {
                    if (mu7Var2 instanceof e7a) {
                        return;
                    }
                    wr2 wr2Var2 = new wr2(objectVolatile, (cc1) mu7Var2, (vv4) null, (CancellationException) null, 28);
                    while (true) {
                        wr2 wr2Var3 = wr2Var2;
                        Unsafe unsafe4 = cy.a;
                        gc1Var2 = gc1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(gc1Var2, n, objectVolatile, wr2Var3);
                        wr2Var2 = wr2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(gc1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            gc1Var = gc1Var2;
                        }
                    }
                    this = gc1Var2;
                    mu7Var = mu7Var2;
                }
            }
            gc1Var2 = gc1Var;
            this = gc1Var2;
            mu7Var = mu7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return cy.a.getObjectVolatile((ir3) this.d, ir3.n) != null;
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
        gc1 gc1Var;
        Unsafe unsafe;
        gz2 gz2Var = this.d;
        Throwable th = null;
        ir3 ir3Var = gz2Var instanceof ir3 ? (ir3) gz2Var : null;
        if (ir3Var == null) {
            return;
        }
        long j = ir3.n;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(ir3Var, j);
            sv2 sv2Var = hgc.b;
            if (objectVolatile != sv2Var) {
                gc1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    pb5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(ir3Var, ir3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ir3Var, j) == objectVolatile);
                jh6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1 gc1Var2 = this;
                gc1Var = gc1Var2;
                if (unsafe2.compareAndSwapObject(ir3Var, ir3.n, sv2Var, gc1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(ir3Var, j) != sv2Var) {
                    break;
                } else {
                    this = gc1Var;
                }
            }
            this = gc1Var;
        }
    }
}
