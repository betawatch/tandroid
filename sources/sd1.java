// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class sd1 extends pv3 implements qd1, l23, ste {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final o13 d;
    public final b23 e;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(sd1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(sd1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(sd1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public sd1(int i, o13 o13Var) {
        super(i);
        this.d = o13Var;
        this.e = o13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(x18 x18Var, Object obj, int i, l15 l15Var) {
        if (obj instanceof iu2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (l15Var != null || (x18Var instanceof od1)) {
            return new gu2(obj, x18Var instanceof od1 ? (od1) x18Var : null, l15Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(x18 x18Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + x18Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, l15 l15Var) {
        B(obj, this.c, l15Var);
    }

    public final void B(Object obj, int i, l15 l15Var) {
        sd1 sd1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof x18)) {
                sd1 sd1Var2 = this;
                if (objectVolatile instanceof ud1) {
                    ud1 ud1Var = (ud1) objectVolatile;
                    if (unsafe.compareAndSwapInt(ud1Var, ud1.c, 0, 1)) {
                        if (l15Var != null) {
                            sd1Var2.k(l15Var, ud1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                we5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((x18) objectVolatile, obj, i, l15Var);
            while (true) {
                Unsafe unsafe2 = cz.a;
                sd1Var = this;
                if (unsafe2.compareAndSwapObject(sd1Var, n, objectVolatile, D)) {
                    if (!sd1Var.w()) {
                        sd1Var.n();
                    }
                    sd1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(sd1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = sd1Var;
                }
            }
            this = sd1Var;
        }
    }

    public final void C(e23 e23Var) {
        o13 o13Var = this.d;
        nv3 nv3Var = o13Var instanceof nv3 ? (nv3) o13Var : null;
        B(fce.a, (nv3Var != null ? nv3Var.d : null) == e23Var ? 4 : this.c, null);
    }

    public final cy2 E(Object obj, l15 l15Var) {
        sd1 sd1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof x18)) {
                return null;
            }
            Object D = D((x18) objectVolatile, obj, this.c, l15Var);
            while (true) {
                Unsafe unsafe2 = cz.a;
                sd1Var = this;
                if (unsafe2.compareAndSwapObject(sd1Var, n, objectVolatile, D)) {
                    boolean w = sd1Var.w();
                    cy2 cy2Var = nb3.a;
                    if (!w) {
                        sd1Var.n();
                    }
                    return cy2Var;
                }
                if (unsafe2.getObjectVolatile(sd1Var, j) != objectVolatile) {
                    break;
                }
                this = sd1Var;
            }
            this = sd1Var;
        }
    }

    @Override // ste
    public final void a(kga kgaVar, int i) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                ujd.b("invokeOnCancellation should be called at most once");
                return;
            }
            sd1 sd1Var = this;
            if (unsafe.compareAndSwapInt(sd1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                sd1Var.v(kgaVar);
                return;
            }
            this = sd1Var;
        }
    }

    @Override // qd1
    public final cy2 b(Object obj, l15 l15Var) {
        return E(obj, l15Var);
    }

    @Override // pv3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        sd1 sd1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof x18) {
                ujd.b("Not completed");
                return;
            }
            if (objectVolatile instanceof iu2) {
                return;
            }
            if (objectVolatile instanceof gu2) {
                gu2 gu2Var = (gu2) objectVolatile;
                if (gu2Var.e != null) {
                    ujd.b("Must be called at most once");
                    return;
                }
                gu2 a = gu2.a(gu2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    sd1 sd1Var2 = this;
                    if (unsafe2.compareAndSwapObject(sd1Var2, n, objectVolatile, a)) {
                        od1 od1Var = gu2Var.b;
                        if (od1Var != null) {
                            sd1Var2.j(od1Var, cancellationException);
                        }
                        l15 l15Var = gu2Var.c;
                        if (l15Var != null) {
                            sd1Var2.k(l15Var, cancellationException, gu2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(sd1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        sd1Var = sd1Var2;
                        break;
                    }
                    this = sd1Var2;
                }
            } else {
                sd1 sd1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                gu2 gu2Var2 = new gu2(objectVolatile, (od1) null, (l15) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    gu2 gu2Var3 = gu2Var2;
                    Unsafe unsafe3 = cz.a;
                    sd1Var = sd1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(sd1Var, n, objectVolatile, gu2Var3);
                    gu2Var2 = gu2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(sd1Var, j) != objectVolatile) {
                        break;
                    } else {
                        sd1Var3 = sd1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = sd1Var;
        }
    }

    @Override // pv3
    public final o13 d() {
        return this.d;
    }

    @Override // qd1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // pv3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // pv3
    public final Object g(Object obj) {
        return obj instanceof gu2 ? ((gu2) obj).a : obj;
    }

    @Override // l23
    public final l23 getCallerFrame() {
        o13 o13Var = this.d;
        if (o13Var instanceof l23) {
            return (l23) o13Var;
        }
        return null;
    }

    @Override // o13
    public final b23 getContext() {
        return this.e;
    }

    @Override // pv3
    public final Object i() {
        return r();
    }

    public final void j(od1 od1Var, Throwable th) {
        try {
            od1Var.a(th);
        } catch (Throwable th2) {
            qlg.a(this.e, new ju2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(l15 l15Var, Throwable th, Object obj) {
        b23 b23Var = this.e;
        try {
            l15Var.a(th, obj, b23Var);
        } catch (Throwable th2) {
            qlg.a(b23Var, new ju2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(kga kgaVar, Throwable th) {
        b23 b23Var = this.e;
        int intVolatile = cz.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            ujd.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            kgaVar.h(intVolatile, b23Var);
        } catch (Throwable th2) {
            qlg.a(b23Var, new ju2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        sd1 sd1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof x18)) {
                return false;
            }
            ud1 ud1Var = new ud1(this, th, (objectVolatile instanceof od1) || (objectVolatile instanceof kga));
            while (true) {
                Unsafe unsafe2 = cz.a;
                sd1Var = this;
                if (unsafe2.compareAndSwapObject(sd1Var, n, objectVolatile, ud1Var)) {
                    x18 x18Var = (x18) objectVolatile;
                    if (x18Var instanceof od1) {
                        sd1Var.j((od1) objectVolatile, th);
                    } else if (x18Var instanceof kga) {
                        sd1Var.l((kga) objectVolatile, th);
                    }
                    if (!sd1Var.w()) {
                        sd1Var.n();
                    }
                    sd1Var.o(sd1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(sd1Var, j) != objectVolatile) {
                    break;
                }
                this = sd1Var;
            }
            this = sd1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cz.a;
        long j = h;
        tv3 tv3Var = (tv3) unsafe.getObjectVolatile(this, j);
        if (tv3Var == null) {
            return;
        }
        tv3Var.dispose();
        unsafe.putObjectVolatile(this, j, w18.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    ujd.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                o13 o13Var = this.d;
                if (!z && (o13Var instanceof nv3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        nv3 nv3Var = (nv3) o13Var;
                        e23 e23Var = nv3Var.d;
                        b23 context = nv3Var.e.getContext();
                        if (e23Var.e(context)) {
                            e23Var.d(context, this);
                            return;
                        }
                        tb4 a = ptd.a();
                        if (a.c >= 4294967296L) {
                            ju juVar = a.e;
                            if (juVar == null) {
                                juVar = new ju();
                                a.e = juVar;
                            }
                            juVar.addLast(this);
                            return;
                        }
                        a.j(true);
                        try {
                            ppg.a(this, o13Var, true);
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
                ppg.a(this, o13Var, z);
                return;
            }
            sd1 sd1Var = this;
            if (unsafe.compareAndSwapInt(sd1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = sd1Var;
            }
        }
    }

    public Throwable p(l86 l86Var) {
        return l86Var.getCancellationException();
    }

    public final Object q() {
        x76 x76Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    ujd.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof iu2) {
                    throw ((iu2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (x76Var = (x76) this.e.get(vt7.b)) == null || x76Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = x76Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            sd1 sd1Var = this;
            if (unsafe.compareAndSwapInt(sd1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((tv3) unsafe.getObjectVolatile(sd1Var, h)) == null) {
                    sd1Var.t();
                }
                if (w) {
                    sd1Var.z();
                }
                return k23.a;
            }
            this = sd1Var;
        }
    }

    public final Object r() {
        return cz.a.getObjectVolatile(this, n);
    }

    @Override // o13
    public final void resumeWith(Object obj) {
        Throwable a = qu9.a(obj);
        if (a != null) {
            obj = new iu2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        tv3 t = t();
        if (t == null || (r() instanceof x18)) {
            return;
        }
        t.dispose();
        cz.a.putObjectVolatile(this, h, w18.a);
    }

    public final tv3 t() {
        x76 x76Var = (x76) this.e.get(vt7.b);
        if (x76Var == null) {
            return null;
        }
        tv3 c = pxg.c(x76Var, true, new cl2(this));
        while (true) {
            Unsafe unsafe = cz.a;
            long j = h;
            sd1 sd1Var = this;
            if (unsafe.compareAndSwapObject(sd1Var, j, (Object) null, c) || unsafe.getObjectVolatile(sd1Var, j) != null) {
                break;
            }
            this = sd1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(he3.b(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof x18 ? "Active" : r instanceof ud1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(he3.a(this));
        return sb.toString();
    }

    public final void u(v05 v05Var) {
        v(new nd1(v05Var, (byte) 1));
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
    public final void v(x18 x18Var) {
        x18 x18Var2;
        sd1 sd1Var;
        sd1 sd1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = cz.a;
                    sd1 sd1Var3 = this;
                    x18 x18Var3 = x18Var;
                    sd1Var = sd1Var3;
                    x18Var2 = x18Var3;
                    if (!unsafe3.compareAndSwapObject(sd1Var3, n, objectVolatile, x18Var3)) {
                        if (unsafe3.getObjectVolatile(sd1Var, j) != objectVolatile) {
                            break;
                        }
                        this = sd1Var;
                        x18Var = x18Var2;
                    } else {
                        return;
                    }
                }
            } else {
                x18Var2 = x18Var;
                sd1Var = this;
                if ((objectVolatile instanceof od1) || (objectVolatile instanceof kga)) {
                    break;
                }
                if (objectVolatile instanceof iu2) {
                    iu2 iu2Var = (iu2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(iu2Var, iu2.b, 0, 1)) {
                        x(x18Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof ud1) {
                        Throwable th = iu2Var.a;
                        if (x18Var2 instanceof od1) {
                            sd1Var.j((od1) x18Var2, th);
                            return;
                        } else {
                            sd1Var.l((kga) x18Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof gu2) {
                    gu2 gu2Var = (gu2) objectVolatile;
                    if (gu2Var.b != null) {
                        x(x18Var2, objectVolatile);
                        throw null;
                    }
                    if (x18Var2 instanceof kga) {
                        return;
                    }
                    od1 od1Var = (od1) x18Var2;
                    Throwable th2 = gu2Var.e;
                    if (th2 != null) {
                        sd1Var.j(od1Var, th2);
                        return;
                    }
                    gu2 a = gu2.a(gu2Var, od1Var, null, 29);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(sd1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(sd1Var, j) == objectVolatile);
                } else {
                    if (x18Var2 instanceof kga) {
                        return;
                    }
                    gu2 gu2Var2 = new gu2(objectVolatile, (od1) x18Var2, (l15) null, (CancellationException) null, 28);
                    while (true) {
                        gu2 gu2Var3 = gu2Var2;
                        Unsafe unsafe4 = cz.a;
                        sd1Var2 = sd1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(sd1Var2, n, objectVolatile, gu2Var3);
                        gu2Var2 = gu2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(sd1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            sd1Var = sd1Var2;
                        }
                    }
                    this = sd1Var2;
                    x18Var = x18Var2;
                }
            }
            sd1Var2 = sd1Var;
            this = sd1Var2;
            x18Var = x18Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return cz.a.getObjectVolatile((nv3) this.d, nv3.n) != null;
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
        sd1 sd1Var;
        Unsafe unsafe;
        o13 o13Var = this.d;
        Throwable th = null;
        nv3 nv3Var = o13Var instanceof nv3 ? (nv3) o13Var : null;
        if (nv3Var == null) {
            return;
        }
        long j = nv3.n;
        loop0: while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(nv3Var, j);
            cy2 cy2Var = m9f.b;
            if (objectVolatile != cy2Var) {
                sd1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    we5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(nv3Var, nv3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(nv3Var, j) == objectVolatile);
                no6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                sd1 sd1Var2 = this;
                sd1Var = sd1Var2;
                if (unsafe2.compareAndSwapObject(nv3Var, nv3.n, cy2Var, sd1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(nv3Var, j) != cy2Var) {
                    break;
                } else {
                    this = sd1Var;
                }
            }
            this = sd1Var;
        }
    }
}
