// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class jc1 extends xr3 implements hc1, n03, ryc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final qz2 d;
    public final d03 e;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(jc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(jc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(jc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public jc1(int i, qz2 qz2Var) {
        super(i);
        this.d = qz2Var;
        this.e = qz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(wu7 wu7Var, Object obj, int i, gw4 gw4Var) {
        if (obj instanceof js2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (gw4Var != null || (wu7Var instanceof fc1)) {
            return new hs2(obj, wu7Var instanceof fc1 ? (fc1) wu7Var : null, gw4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(wu7 wu7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + wu7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, gw4 gw4Var) {
        B(obj, this.c, gw4Var);
    }

    public final void B(Object obj, int i, gw4 gw4Var) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof wu7)) {
                jc1 jc1Var2 = this;
                if (objectVolatile instanceof lc1) {
                    lc1 lc1Var = (lc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(lc1Var, lc1.c, 0, 1)) {
                        if (gw4Var != null) {
                            jc1Var2.k(gw4Var, lc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                e95.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((wu7) objectVolatile, obj, i, gw4Var);
            while (true) {
                Unsafe unsafe2 = cy.a;
                jc1Var = this;
                if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, D)) {
                    if (!jc1Var.w()) {
                        jc1Var.n();
                    }
                    jc1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(jc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = jc1Var;
                }
            }
            this = jc1Var;
        }
    }

    public final void C(g03 g03Var) {
        qz2 qz2Var = this.d;
        vr3 vr3Var = qz2Var instanceof vr3 ? (vr3) qz2Var : null;
        B(fjc.a, (vr3Var != null ? vr3Var.d : null) == g03Var ? 4 : this.c, null);
    }

    public final vk9 E(Object obj, gw4 gw4Var) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof wu7)) {
                return null;
            }
            Object D = D((wu7) objectVolatile, obj, this.c, gw4Var);
            while (true) {
                Unsafe unsafe2 = cy.a;
                jc1Var = this;
                if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, D)) {
                    boolean w = jc1Var.w();
                    vk9 vk9Var = i83.a;
                    if (!w) {
                        jc1Var.n();
                    }
                    return vk9Var;
                }
                if (unsafe2.getObjectVolatile(jc1Var, j) != objectVolatile) {
                    break;
                }
                this = jc1Var;
            }
            this = jc1Var;
        }
    }

    @Override // ryc
    public final void a(c8a c8aVar, int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                irb.b("invokeOnCancellation should be called at most once");
                return;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                jc1Var.v(c8aVar);
                return;
            }
            this = jc1Var;
        }
    }

    @Override // hc1
    public final vk9 b(Object obj, gw4 gw4Var) {
        return E(obj, gw4Var);
    }

    @Override // xr3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof wu7) {
                irb.b("Not completed");
                return;
            }
            if (objectVolatile instanceof js2) {
                return;
            }
            if (objectVolatile instanceof hs2) {
                hs2 hs2Var = (hs2) objectVolatile;
                if (hs2Var.e != null) {
                    irb.b("Must be called at most once");
                    return;
                }
                hs2 a = hs2.a(hs2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = cy.a;
                    jc1 jc1Var2 = this;
                    if (unsafe2.compareAndSwapObject(jc1Var2, n, objectVolatile, a)) {
                        fc1 fc1Var = hs2Var.b;
                        if (fc1Var != null) {
                            jc1Var2.j(fc1Var, cancellationException);
                        }
                        gw4 gw4Var = hs2Var.c;
                        if (gw4Var != null) {
                            jc1Var2.k(gw4Var, cancellationException, hs2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(jc1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        jc1Var = jc1Var2;
                        break;
                    }
                    this = jc1Var2;
                }
            } else {
                jc1 jc1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                hs2 hs2Var2 = new hs2(objectVolatile, (fc1) null, (gw4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    hs2 hs2Var3 = hs2Var2;
                    Unsafe unsafe3 = cy.a;
                    jc1Var = jc1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(jc1Var, n, objectVolatile, hs2Var3);
                    hs2Var2 = hs2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(jc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        jc1Var3 = jc1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = jc1Var;
        }
    }

    @Override // xr3
    public final qz2 d() {
        return this.d;
    }

    @Override // hc1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // xr3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // xr3
    public final Object g(Object obj) {
        return obj instanceof hs2 ? ((hs2) obj).a : obj;
    }

    @Override // n03
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.d;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.e;
    }

    @Override // xr3
    public final Object i() {
        return r();
    }

    public final void j(fc1 fc1Var, Throwable th) {
        try {
            fc1Var.a(th);
        } catch (Throwable th2) {
            gpe.a(this.e, new ks2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(gw4 gw4Var, Throwable th, Object obj) {
        d03 d03Var = this.e;
        try {
            gw4Var.a(th, obj, d03Var);
        } catch (Throwable th2) {
            gpe.a(d03Var, new ks2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(c8a c8aVar, Throwable th) {
        d03 d03Var = this.e;
        int intVolatile = cy.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            irb.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            c8aVar.h(intVolatile, d03Var);
        } catch (Throwable th2) {
            gpe.a(d03Var, new ks2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        jc1 jc1Var;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof wu7)) {
                return false;
            }
            lc1 lc1Var = new lc1(this, th, (objectVolatile instanceof fc1) || (objectVolatile instanceof c8a));
            while (true) {
                Unsafe unsafe2 = cy.a;
                jc1Var = this;
                if (unsafe2.compareAndSwapObject(jc1Var, n, objectVolatile, lc1Var)) {
                    wu7 wu7Var = (wu7) objectVolatile;
                    if (wu7Var instanceof fc1) {
                        jc1Var.j((fc1) objectVolatile, th);
                    } else if (wu7Var instanceof c8a) {
                        jc1Var.l((c8a) objectVolatile, th);
                    }
                    if (!jc1Var.w()) {
                        jc1Var.n();
                    }
                    jc1Var.o(jc1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(jc1Var, j) != objectVolatile) {
                    break;
                }
                this = jc1Var;
            }
            this = jc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cy.a;
        long j = h;
        bs3 bs3Var = (bs3) unsafe.getObjectVolatile(this, j);
        if (bs3Var == null) {
            return;
        }
        bs3Var.dispose();
        unsafe.putObjectVolatile(this, j, vu7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    irb.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                qz2 qz2Var = this.d;
                if (!z && (qz2Var instanceof vr3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        vr3 vr3Var = (vr3) qz2Var;
                        g03 g03Var = vr3Var.d;
                        d03 context = vr3Var.e.getContext();
                        if (g03Var.d(context)) {
                            g03Var.c(context, this);
                            return;
                        }
                        v74 a = d1c.a();
                        if (a.c >= 4294967296L) {
                            kt ktVar = a.e;
                            if (ktVar == null) {
                                ktVar = new kt();
                                a.e = ktVar;
                            }
                            ktVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            wte.a(this, qz2Var, true);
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
                wte.a(this, qz2Var, z);
                return;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = jc1Var;
            }
        }
    }

    public Throwable p(d26 d26Var) {
        return d26Var.getCancellationException();
    }

    public final Object q() {
        p16 p16Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cy.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    irb.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof js2) {
                    throw ((js2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (p16Var = (p16) this.e.get(xl5.c)) == null || p16Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = p16Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapInt(jc1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((bs3) unsafe.getObjectVolatile(jc1Var, h)) == null) {
                    jc1Var.t();
                }
                if (w) {
                    jc1Var.z();
                }
                return m03.a;
            }
            this = jc1Var;
        }
    }

    public final Object r() {
        return cy.a.getObjectVolatile(this, n);
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = zm9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        bs3 t = t();
        if (t == null || (r() instanceof wu7)) {
            return;
        }
        t.dispose();
        cy.a.putObjectVolatile(this, h, vu7.a);
    }

    public final bs3 t() {
        p16 p16Var = (p16) this.e.get(xl5.c);
        if (p16Var == null) {
            return null;
        }
        bs3 c = i1f.c(p16Var, true, new gj2(this));
        while (true) {
            Unsafe unsafe = cy.a;
            long j = h;
            jc1 jc1Var = this;
            if (unsafe.compareAndSwapObject(jc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(jc1Var, j) != null) {
                break;
            }
            this = jc1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(gc3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof wu7 ? "Active" : r instanceof lc1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(gc3.a(this));
        return sb.toString();
    }

    public final void u(qv4 qv4Var) {
        v(new ec1(qv4Var, (byte) 1));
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
    public final void v(wu7 wu7Var) {
        wu7 wu7Var2;
        jc1 jc1Var;
        jc1 jc1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = cy.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = cy.a;
                    jc1 jc1Var3 = this;
                    wu7 wu7Var3 = wu7Var;
                    jc1Var = jc1Var3;
                    wu7Var2 = wu7Var3;
                    if (!unsafe3.compareAndSwapObject(jc1Var3, n, objectVolatile, wu7Var3)) {
                        if (unsafe3.getObjectVolatile(jc1Var, j) != objectVolatile) {
                            break;
                        }
                        this = jc1Var;
                        wu7Var = wu7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                wu7Var2 = wu7Var;
                jc1Var = this;
                if ((objectVolatile instanceof fc1) || (objectVolatile instanceof c8a)) {
                    break;
                }
                if (objectVolatile instanceof js2) {
                    js2 js2Var = (js2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(js2Var, js2.b, 0, 1)) {
                        x(wu7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof lc1) {
                        Throwable th = js2Var.a;
                        if (wu7Var2 instanceof fc1) {
                            jc1Var.j((fc1) wu7Var2, th);
                            return;
                        } else {
                            jc1Var.l((c8a) wu7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof hs2) {
                    hs2 hs2Var = (hs2) objectVolatile;
                    if (hs2Var.b != null) {
                        x(wu7Var2, objectVolatile);
                        throw null;
                    }
                    if (wu7Var2 instanceof c8a) {
                        return;
                    }
                    fc1 fc1Var = (fc1) wu7Var2;
                    Throwable th2 = hs2Var.e;
                    if (th2 != null) {
                        jc1Var.j(fc1Var, th2);
                        return;
                    }
                    hs2 a = hs2.a(hs2Var, fc1Var, null, 29);
                    do {
                        unsafe = cy.a;
                        if (unsafe.compareAndSwapObject(jc1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(jc1Var, j) == objectVolatile);
                } else {
                    if (wu7Var2 instanceof c8a) {
                        return;
                    }
                    hs2 hs2Var2 = new hs2(objectVolatile, (fc1) wu7Var2, (gw4) null, (CancellationException) null, 28);
                    while (true) {
                        hs2 hs2Var3 = hs2Var2;
                        Unsafe unsafe4 = cy.a;
                        jc1Var2 = jc1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(jc1Var2, n, objectVolatile, hs2Var3);
                        hs2Var2 = hs2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(jc1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            jc1Var = jc1Var2;
                        }
                    }
                    this = jc1Var2;
                    wu7Var = wu7Var2;
                }
            }
            jc1Var2 = jc1Var;
            this = jc1Var2;
            wu7Var = wu7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return cy.a.getObjectVolatile((vr3) this.d, vr3.n) != null;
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
        jc1 jc1Var;
        Unsafe unsafe;
        qz2 qz2Var = this.d;
        Throwable th = null;
        vr3 vr3Var = qz2Var instanceof vr3 ? (vr3) qz2Var : null;
        if (vr3Var == null) {
            return;
        }
        long j = vr3.n;
        loop0: while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(vr3Var, j);
            vk9 vk9Var = ohc.b;
            if (objectVolatile != vk9Var) {
                jc1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    e95.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(vr3Var, vr3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(vr3Var, j) == objectVolatile);
                ei6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = cy.a;
                jc1 jc1Var2 = this;
                jc1Var = jc1Var2;
                if (unsafe2.compareAndSwapObject(vr3Var, vr3.n, vk9Var, jc1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(vr3Var, j) != vk9Var) {
                    break;
                } else {
                    this = jc1Var;
                }
            }
            this = jc1Var;
        }
    }
}
