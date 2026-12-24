// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class gc1 extends ds3 implements ec1, k03, l2d {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final nz2 d;
    public final a03 e;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(gc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public gc1(int i, nz2 nz2Var) {
        super(i);
        this.d = nz2Var;
        this.e = nz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(fw7 fw7Var, Object obj, int i, qw4 qw4Var) {
        if (obj instanceof hs2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (qw4Var != null || (fw7Var instanceof cc1)) {
            return new fs2(obj, fw7Var instanceof cc1 ? (cc1) fw7Var : null, qw4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(fw7 fw7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + fw7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, qw4 qw4Var) {
        B(obj, this.c, qw4Var);
    }

    public final void B(Object obj, int i, qw4 qw4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof fw7)) {
                gc1 gc1Var2 = this;
                if (objectVolatile instanceof ic1) {
                    ic1 ic1Var = (ic1) objectVolatile;
                    if (unsafe.compareAndSwapInt(ic1Var, ic1.c, 0, 1)) {
                        if (qw4Var != null) {
                            gc1Var2.k(qw4Var, ic1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ad5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((fw7) objectVolatile, obj, i, qw4Var);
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

    public final void C(d03 d03Var) {
        nz2 nz2Var = this.d;
        bs3 bs3Var = nz2Var instanceof bs3 ? (bs3) nz2Var : null;
        B(emc.a, (bs3Var != null ? bs3Var.d : null) == d03Var ? 4 : this.c, null);
    }

    public final kf3 E(Object obj, qw4 qw4Var) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof fw7)) {
                return null;
            }
            Object D = D((fw7) objectVolatile, obj, this.c, qw4Var);
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, D)) {
                    boolean w = gc1Var.w();
                    kf3 kf3Var = d83.a;
                    if (!w) {
                        gc1Var.n();
                    }
                    return kf3Var;
                }
                if (unsafe2.getObjectVolatile(gc1Var, j) != objectVolatile) {
                    break;
                }
                this = gc1Var;
            }
            this = gc1Var;
        }
    }

    @Override // l2d
    public final void a(daa daaVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                cub.b("invokeOnCancellation should be called at most once");
                return;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                gc1Var.v(daaVar);
                return;
            }
            this = gc1Var;
        }
    }

    @Override // ec1
    public final kf3 b(Object obj, qw4 qw4Var) {
        return E(obj, qw4Var);
    }

    @Override // ds3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof fw7) {
                cub.b("Not completed");
                return;
            }
            if (objectVolatile instanceof hs2) {
                return;
            }
            if (objectVolatile instanceof fs2) {
                fs2 fs2Var = (fs2) objectVolatile;
                if (fs2Var.e != null) {
                    cub.b("Must be called at most once");
                    return;
                }
                fs2 a = fs2.a(fs2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    gc1 gc1Var2 = this;
                    if (unsafe2.compareAndSwapObject(gc1Var2, n, objectVolatile, a)) {
                        cc1 cc1Var = fs2Var.b;
                        if (cc1Var != null) {
                            gc1Var2.j(cc1Var, cancellationException);
                        }
                        qw4 qw4Var = fs2Var.c;
                        if (qw4Var != null) {
                            gc1Var2.k(qw4Var, cancellationException, fs2Var.a);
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
                fs2 fs2Var2 = new fs2(objectVolatile, (cc1) null, (qw4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    fs2 fs2Var3 = fs2Var2;
                    Unsafe unsafe3 = cy.a;
                    gc1Var = gc1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(gc1Var, n, objectVolatile, fs2Var3);
                    fs2Var2 = fs2Var3;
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

    @Override // ds3
    public final nz2 d() {
        return this.d;
    }

    @Override // ec1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // ds3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // ds3
    public final Object g(Object obj) {
        return obj instanceof fs2 ? ((fs2) obj).a : obj;
    }

    @Override // k03
    public final k03 getCallerFrame() {
        nz2 nz2Var = this.d;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    @Override // nz2
    public final a03 getContext() {
        return this.e;
    }

    @Override // ds3
    public final Object i() {
        return r();
    }

    public final void j(cc1 cc1Var, Throwable th) {
        try {
            cc1Var.a(th);
        } catch (Throwable th2) {
            pse.a(this.e, new is2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(qw4 qw4Var, Throwable th, Object obj) {
        a03 a03Var = this.e;
        try {
            qw4Var.a(th, obj, a03Var);
        } catch (Throwable th2) {
            pse.a(a03Var, new is2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(daa daaVar, Throwable th) {
        a03 a03Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            cub.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            daaVar.h(intVolatile, a03Var);
        } catch (Throwable th2) {
            pse.a(a03Var, new is2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        gc1 gc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof fw7)) {
                return false;
            }
            ic1 ic1Var = new ic1(this, th, (objectVolatile instanceof cc1) || (objectVolatile instanceof daa));
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1Var = this;
                if (unsafe2.compareAndSwapObject(gc1Var, n, objectVolatile, ic1Var)) {
                    fw7 fw7Var = (fw7) objectVolatile;
                    if (fw7Var instanceof cc1) {
                        gc1Var.j((cc1) objectVolatile, th);
                    } else if (fw7Var instanceof daa) {
                        gc1Var.l((daa) objectVolatile, th);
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
        hs3 hs3Var = (hs3) unsafe.getObjectVolatile(this, j);
        if (hs3Var == null) {
            return;
        }
        hs3Var.dispose();
        unsafe.putObjectVolatile(this, j, ew7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    cub.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                nz2 nz2Var = this.d;
                if (!z && (nz2Var instanceof bs3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        bs3 bs3Var = (bs3) nz2Var;
                        d03 d03Var = bs3Var.d;
                        a03 context = bs3Var.e.getContext();
                        if (d03Var.e(context)) {
                            d03Var.d(context, this);
                            return;
                        }
                        v74 a = y3c.a();
                        if (a.c >= 4294967296L) {
                            kt ktVar = a.e;
                            if (ktVar == null) {
                                ktVar = new kt();
                                a.e = ktVar;
                            }
                            ktVar.addLast(this);
                            return;
                        }
                        a.h(true);
                        try {
                            mxe.a(this, nz2Var, true);
                            do {
                            } while (a.j());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                mxe.a(this, nz2Var, z);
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

    public Throwable p(t26 t26Var) {
        return t26Var.getCancellationException();
    }

    public final Object q() {
        f26 f26Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    cub.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof hs2) {
                    throw ((hs2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (f26Var = (f26) this.e.get(nm5.c)) == null || f26Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = f26Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            gc1 gc1Var = this;
            if (unsafe.compareAndSwapInt(gc1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((hs3) unsafe.getObjectVolatile(gc1Var, h)) == null) {
                    gc1Var.t();
                }
                if (w) {
                    gc1Var.z();
                }
                return j03.a;
            }
            this = gc1Var;
        }
    }

    public final Object r() {
        return cy.a.getObjectVolatile(this, n);
    }

    @Override // nz2
    public final void resumeWith(Object obj) {
        Throwable a = bp9.a(obj);
        if (a != null) {
            obj = new hs2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        hs3 t = t();
        if (t == null || (r() instanceof fw7)) {
            return;
        }
        t.dispose();
        cy.a.putObjectVolatile(this, h, ew7.a);
    }

    public final hs3 t() {
        f26 f26Var = (f26) this.e.get(nm5.c);
        if (f26Var == null) {
            return null;
        }
        hs3 c = x4f.c(f26Var, true, new gj2(this));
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
        sb.append(bc3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof fw7 ? "Active" : r instanceof ic1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(bc3.a(this));
        return sb.toString();
    }

    public final void u(aw4 aw4Var) {
        v(new bc1(aw4Var, (byte) 1));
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
    public final void v(fw7 fw7Var) {
        fw7 fw7Var2;
        gc1 gc1Var;
        gc1 gc1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = cy.a;
                    gc1 gc1Var3 = this;
                    fw7 fw7Var3 = fw7Var;
                    gc1Var = gc1Var3;
                    fw7Var2 = fw7Var3;
                    if (!unsafe3.compareAndSwapObject(gc1Var3, n, objectVolatile, fw7Var3)) {
                        if (unsafe3.getObjectVolatile(gc1Var, j) != objectVolatile) {
                            break;
                        }
                        this = gc1Var;
                        fw7Var = fw7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                fw7Var2 = fw7Var;
                gc1Var = this;
                if ((objectVolatile instanceof cc1) || (objectVolatile instanceof daa)) {
                    break;
                }
                if (objectVolatile instanceof hs2) {
                    hs2 hs2Var = (hs2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(hs2Var, hs2.b, 0, 1)) {
                        x(fw7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof ic1) {
                        Throwable th = hs2Var.a;
                        if (fw7Var2 instanceof cc1) {
                            gc1Var.j((cc1) fw7Var2, th);
                            return;
                        } else {
                            gc1Var.l((daa) fw7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof fs2) {
                    fs2 fs2Var = (fs2) objectVolatile;
                    if (fs2Var.b != null) {
                        x(fw7Var2, objectVolatile);
                        throw null;
                    }
                    if (fw7Var2 instanceof daa) {
                        return;
                    }
                    cc1 cc1Var = (cc1) fw7Var2;
                    Throwable th2 = fs2Var.e;
                    if (th2 != null) {
                        gc1Var.j(cc1Var, th2);
                        return;
                    }
                    fs2 a = fs2.a(fs2Var, cc1Var, null, 29);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(gc1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(gc1Var, j) == objectVolatile);
                } else {
                    if (fw7Var2 instanceof daa) {
                        return;
                    }
                    fs2 fs2Var2 = new fs2(objectVolatile, (cc1) fw7Var2, (qw4) null, (CancellationException) null, 28);
                    while (true) {
                        fs2 fs2Var3 = fs2Var2;
                        Unsafe unsafe4 = cy.a;
                        gc1Var2 = gc1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(gc1Var2, n, objectVolatile, fs2Var3);
                        fs2Var2 = fs2Var3;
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
                    fw7Var = fw7Var2;
                }
            }
            gc1Var2 = gc1Var;
            this = gc1Var2;
            fw7Var = fw7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return cy.a.getObjectVolatile((bs3) this.d, bs3.n) != null;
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
        nz2 nz2Var = this.d;
        Throwable th = null;
        bs3 bs3Var = nz2Var instanceof bs3 ? (bs3) nz2Var : null;
        if (bs3Var == null) {
            return;
        }
        long j = bs3.n;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(bs3Var, j);
            kf3 kf3Var = k88.b;
            if (objectVolatile != kf3Var) {
                gc1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ad5.i(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(bs3Var, bs3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(bs3Var, j) == objectVolatile);
                vi6.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                gc1 gc1Var2 = this;
                gc1Var = gc1Var2;
                if (unsafe2.compareAndSwapObject(bs3Var, bs3.n, kf3Var, gc1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(bs3Var, j) != kf3Var) {
                    break;
                } else {
                    this = gc1Var;
                }
            }
            this = gc1Var;
        }
    }
}
