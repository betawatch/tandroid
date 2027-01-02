// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class rb1 extends rp3 implements pb1, ex2, oxf {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final iw2 d;
    public final uw2 e;

    static {
        Unsafe unsafe = iy.a;
        f = unsafe.objectFieldOffset(rb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(rb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(rb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public rb1(int i, iw2 iw2Var) {
        super(i);
        this.d = iw2Var;
        this.e = iw2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(qp7 qp7Var, Object obj, int i, dt4 dt4Var) {
        if (obj instanceof jp2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (dt4Var != null || (qp7Var instanceof nb1)) {
            return new hp2(obj, qp7Var instanceof nb1 ? (nb1) qp7Var : null, dt4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(qp7 qp7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + qp7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, dt4 dt4Var) {
        B(obj, this.c, dt4Var);
    }

    public final void B(Object obj, int i, dt4 dt4Var) {
        rb1 rb1Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof qp7)) {
                rb1 rb1Var2 = this;
                if (objectVolatile instanceof tb1) {
                    tb1 tb1Var = (tb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(tb1Var, tb1.c, 0, 1)) {
                        if (dt4Var != null) {
                            rb1Var2.k(dt4Var, tb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                g65.k(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((qp7) objectVolatile, obj, i, dt4Var);
            while (true) {
                Unsafe unsafe2 = iy.a;
                rb1Var = this;
                if (unsafe2.compareAndSwapObject(rb1Var, n, objectVolatile, D)) {
                    if (!rb1Var.w()) {
                        rb1Var.n();
                    }
                    rb1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(rb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = rb1Var;
                }
            }
            this = rb1Var;
        }
    }

    public final void C(xw2 xw2Var) {
        iw2 iw2Var = this.d;
        pp3 pp3Var = iw2Var instanceof pp3 ? (pp3) iw2Var : null;
        B(egf.a, (pp3Var != null ? pp3Var.d : null) == xw2Var ? 4 : this.c, null);
    }

    public final za4 E(Object obj, dt4 dt4Var) {
        rb1 rb1Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof qp7)) {
                return null;
            }
            Object D = D((qp7) objectVolatile, obj, this.c, dt4Var);
            while (true) {
                Unsafe unsafe2 = iy.a;
                rb1Var = this;
                if (unsafe2.compareAndSwapObject(rb1Var, n, objectVolatile, D)) {
                    boolean w = rb1Var.w();
                    za4 za4Var = z53.a;
                    if (!w) {
                        rb1Var.n();
                    }
                    return za4Var;
                }
                if (unsafe2.getObjectVolatile(rb1Var, j) != objectVolatile) {
                    break;
                }
                this = rb1Var;
            }
            this = rb1Var;
        }
    }

    @Override // oxf
    public final void a(zy9 zy9Var, int i) {
        while (true) {
            Unsafe unsafe = iy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                fce.b("invokeOnCancellation should be called at most once");
                return;
            }
            rb1 rb1Var = this;
            if (unsafe.compareAndSwapInt(rb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                rb1Var.v(zy9Var);
                return;
            }
            this = rb1Var;
        }
    }

    @Override // pb1
    public final za4 b(Object obj, dt4 dt4Var) {
        return E(obj, dt4Var);
    }

    @Override // rp3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        rb1 rb1Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof qp7) {
                fce.b("Not completed");
                return;
            }
            if (objectVolatile instanceof jp2) {
                return;
            }
            if (objectVolatile instanceof hp2) {
                hp2 hp2Var = (hp2) objectVolatile;
                if (hp2Var.e != null) {
                    fce.b("Must be called at most once");
                    return;
                }
                hp2 a = hp2.a(hp2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = iy.a;
                    rb1 rb1Var2 = this;
                    if (unsafe2.compareAndSwapObject(rb1Var2, n, objectVolatile, a)) {
                        nb1 nb1Var = hp2Var.b;
                        if (nb1Var != null) {
                            rb1Var2.j(nb1Var, cancellationException);
                        }
                        dt4 dt4Var = hp2Var.c;
                        if (dt4Var != null) {
                            rb1Var2.k(dt4Var, cancellationException, hp2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(rb1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        rb1Var = rb1Var2;
                        break;
                    }
                    this = rb1Var2;
                }
            } else {
                rb1 rb1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                hp2 hp2Var2 = new hp2(objectVolatile, (nb1) null, (dt4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    hp2 hp2Var3 = hp2Var2;
                    Unsafe unsafe3 = iy.a;
                    rb1Var = rb1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(rb1Var, n, objectVolatile, hp2Var3);
                    hp2Var2 = hp2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(rb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        rb1Var3 = rb1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = rb1Var;
        }
    }

    @Override // rp3
    public final iw2 d() {
        return this.d;
    }

    @Override // pb1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // rp3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // rp3
    public final Object g(Object obj) {
        return obj instanceof hp2 ? ((hp2) obj).a : obj;
    }

    @Override // ex2
    public final ex2 getCallerFrame() {
        iw2 iw2Var = this.d;
        if (iw2Var instanceof ex2) {
            return (ex2) iw2Var;
        }
        return null;
    }

    @Override // iw2
    public final uw2 getContext() {
        return this.e;
    }

    @Override // rp3
    public final Object i() {
        return r();
    }

    public final void j(nb1 nb1Var, Throwable th) {
        try {
            nb1Var.a(th);
        } catch (Throwable th2) {
            tqh.a(this.e, new kp2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(dt4 dt4Var, Throwable th, Object obj) {
        uw2 uw2Var = this.e;
        try {
            dt4Var.a(th, obj, uw2Var);
        } catch (Throwable th2) {
            tqh.a(uw2Var, new kp2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(zy9 zy9Var, Throwable th) {
        uw2 uw2Var = this.e;
        int intVolatile = iy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            fce.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            zy9Var.h(intVolatile, uw2Var);
        } catch (Throwable th2) {
            tqh.a(uw2Var, new kp2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        rb1 rb1Var;
        while (true) {
            Unsafe unsafe = iy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof qp7)) {
                return false;
            }
            tb1 tb1Var = new tb1(this, th, (objectVolatile instanceof nb1) || (objectVolatile instanceof zy9));
            while (true) {
                Unsafe unsafe2 = iy.a;
                rb1Var = this;
                if (unsafe2.compareAndSwapObject(rb1Var, n, objectVolatile, tb1Var)) {
                    qp7 qp7Var = (qp7) objectVolatile;
                    if (qp7Var instanceof nb1) {
                        rb1Var.j((nb1) objectVolatile, th);
                    } else if (qp7Var instanceof zy9) {
                        rb1Var.l((zy9) objectVolatile, th);
                    }
                    if (!rb1Var.w()) {
                        rb1Var.n();
                    }
                    rb1Var.o(rb1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(rb1Var, j) != objectVolatile) {
                    break;
                }
                this = rb1Var;
            }
            this = rb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = iy.a;
        long j = h;
        vp3 vp3Var = (vp3) unsafe.getObjectVolatile(this, j);
        if (vp3Var == null) {
            return;
        }
        vp3Var.dispose();
        unsafe.putObjectVolatile(this, j, pp7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = iy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    fce.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                iw2 iw2Var = this.d;
                if (!z && (iw2Var instanceof pp3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        pp3 pp3Var = (pp3) iw2Var;
                        xw2 xw2Var = pp3Var.d;
                        uw2 context = pp3Var.e.getContext();
                        if (xw2Var.e(context)) {
                            xw2Var.d(context, this);
                            return;
                        }
                        n44 a = cye.a();
                        if (a.c >= 4294967296L) {
                            wt wtVar = a.e;
                            if (wtVar == null) {
                                wtVar = new wt();
                                a.e = wtVar;
                            }
                            wtVar.addLast(this);
                            return;
                        }
                        a.j(true);
                        try {
                            euh.a(this, iw2Var, true);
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
                euh.a(this, iw2Var, z);
                return;
            }
            rb1 rb1Var = this;
            if (unsafe.compareAndSwapInt(rb1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = rb1Var;
            }
        }
    }

    public Throwable p(jx5 jx5Var) {
        return jx5Var.getCancellationException();
    }

    public final Object q() {
        vw5 vw5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = iy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    fce.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof jp2) {
                    throw ((jp2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (vw5Var = (vw5) this.e.get(qh7.c)) == null || vw5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = vw5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            rb1 rb1Var = this;
            if (unsafe.compareAndSwapInt(rb1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((vp3) unsafe.getObjectVolatile(rb1Var, h)) == null) {
                    rb1Var.t();
                }
                if (w) {
                    rb1Var.z();
                }
                return dx2.a;
            }
            this = rb1Var;
        }
    }

    public final Object r() {
        return iy.a.getObjectVolatile(this, n);
    }

    @Override // iw2
    public final void resumeWith(Object obj) {
        Throwable a = ue9.a(obj);
        if (a != null) {
            obj = new jp2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        vp3 t = t();
        if (t == null || (r() instanceof qp7)) {
            return;
        }
        t.dispose();
        iy.a.putObjectVolatile(this, h, pp7.a);
    }

    public final vp3 t() {
        vw5 vw5Var = (vw5) this.e.get(qh7.c);
        if (vw5Var == null) {
            return null;
        }
        vp3 c = r1i.c(vw5Var, true, new jg2(this));
        while (true) {
            Unsafe unsafe = iy.a;
            long j = h;
            rb1 rb1Var = this;
            if (unsafe.compareAndSwapObject(rb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(rb1Var, j) != null) {
                break;
            }
            this = rb1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(s83.b(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof qp7 ? "Active" : r instanceof tb1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(s83.a(this));
        return sb.toString();
    }

    public final void u(ns4 ns4Var) {
        v(new mb1(ns4Var, (byte) 1));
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
    public final void v(qp7 qp7Var) {
        qp7 qp7Var2;
        rb1 rb1Var;
        rb1 rb1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = iy.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = iy.a;
                    rb1 rb1Var3 = this;
                    qp7 qp7Var3 = qp7Var;
                    rb1Var = rb1Var3;
                    qp7Var2 = qp7Var3;
                    if (!unsafe3.compareAndSwapObject(rb1Var3, n, objectVolatile, qp7Var3)) {
                        if (unsafe3.getObjectVolatile(rb1Var, j) != objectVolatile) {
                            break;
                        }
                        this = rb1Var;
                        qp7Var = qp7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                qp7Var2 = qp7Var;
                rb1Var = this;
                if ((objectVolatile instanceof nb1) || (objectVolatile instanceof zy9)) {
                    break;
                }
                if (objectVolatile instanceof jp2) {
                    jp2 jp2Var = (jp2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(jp2Var, jp2.b, 0, 1)) {
                        x(qp7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof tb1) {
                        Throwable th = jp2Var.a;
                        if (qp7Var2 instanceof nb1) {
                            rb1Var.j((nb1) qp7Var2, th);
                            return;
                        } else {
                            rb1Var.l((zy9) qp7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof hp2) {
                    hp2 hp2Var = (hp2) objectVolatile;
                    if (hp2Var.b != null) {
                        x(qp7Var2, objectVolatile);
                        throw null;
                    }
                    if (qp7Var2 instanceof zy9) {
                        return;
                    }
                    nb1 nb1Var = (nb1) qp7Var2;
                    Throwable th2 = hp2Var.e;
                    if (th2 != null) {
                        rb1Var.j(nb1Var, th2);
                        return;
                    }
                    hp2 a = hp2.a(hp2Var, nb1Var, null, 29);
                    do {
                        unsafe = iy.a;
                        if (unsafe.compareAndSwapObject(rb1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(rb1Var, j) == objectVolatile);
                } else {
                    if (qp7Var2 instanceof zy9) {
                        return;
                    }
                    hp2 hp2Var2 = new hp2(objectVolatile, (nb1) qp7Var2, (dt4) null, (CancellationException) null, 28);
                    while (true) {
                        hp2 hp2Var3 = hp2Var2;
                        Unsafe unsafe4 = iy.a;
                        rb1Var2 = rb1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(rb1Var2, n, objectVolatile, hp2Var3);
                        hp2Var2 = hp2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(rb1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            rb1Var = rb1Var2;
                        }
                    }
                    this = rb1Var2;
                    qp7Var = qp7Var2;
                }
            }
            rb1Var2 = rb1Var;
            this = rb1Var2;
            qp7Var = qp7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return iy.a.getObjectVolatile((pp3) this.d, pp3.n) != null;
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
        rb1 rb1Var;
        Unsafe unsafe;
        iw2 iw2Var = this.d;
        Throwable th = null;
        pp3 pp3Var = iw2Var instanceof pp3 ? (pp3) iw2Var : null;
        if (pp3Var == null) {
            return;
        }
        long j = pp3.n;
        loop0: while (true) {
            Object objectVolatile = iy.a.getObjectVolatile(pp3Var, j);
            za4 za4Var = p18.b;
            if (objectVolatile != za4Var) {
                rb1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    g65.k(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = iy.a;
                    if (unsafe.compareAndSwapObject(pp3Var, pp3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(pp3Var, j) == objectVolatile);
                ld6.l("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = iy.a;
                rb1 rb1Var2 = this;
                rb1Var = rb1Var2;
                if (unsafe2.compareAndSwapObject(pp3Var, pp3.n, za4Var, rb1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(pp3Var, j) != za4Var) {
                    break;
                } else {
                    this = rb1Var;
                }
            }
            this = rb1Var;
        }
    }
}
