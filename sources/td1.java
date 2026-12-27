// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class td1 extends qv3 implements rd1, m23, gve {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final p13 d;
    public final c23 e;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(td1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(td1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(td1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public td1(int i, p13 p13Var) {
        super(i);
        this.d = p13Var;
        this.e = p13Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(l28 l28Var, Object obj, int i, m15 m15Var) {
        if (obj instanceof ju2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (m15Var != null || (l28Var instanceof pd1)) {
            return new hu2(obj, l28Var instanceof pd1 ? (pd1) l28Var : null, m15Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(l28 l28Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + l28Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, m15 m15Var) {
        B(obj, this.c, m15Var);
    }

    public final void B(Object obj, int i, m15 m15Var) {
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof l28)) {
                td1 td1Var2 = this;
                if (objectVolatile instanceof vd1) {
                    vd1 vd1Var = (vd1) objectVolatile;
                    if (unsafe.compareAndSwapInt(vd1Var, vd1.c, 0, 1)) {
                        if (m15Var != null) {
                            td1Var2.k(m15Var, vd1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ye5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((l28) objectVolatile, obj, i, m15Var);
            while (true) {
                Unsafe unsafe2 = cz.a;
                td1Var = this;
                if (unsafe2.compareAndSwapObject(td1Var, n, objectVolatile, D)) {
                    if (!td1Var.w()) {
                        td1Var.n();
                    }
                    td1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(td1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = td1Var;
                }
            }
            this = td1Var;
        }
    }

    public final void C(f23 f23Var) {
        p13 p13Var = this.d;
        ov3 ov3Var = p13Var instanceof ov3 ? (ov3) p13Var : null;
        B(rde.a, (ov3Var != null ? ov3Var.d : null) == f23Var ? 4 : this.c, null);
    }

    public final dy2 E(Object obj, m15 m15Var) {
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof l28)) {
                return null;
            }
            Object D = D((l28) objectVolatile, obj, this.c, m15Var);
            while (true) {
                Unsafe unsafe2 = cz.a;
                td1Var = this;
                if (unsafe2.compareAndSwapObject(td1Var, n, objectVolatile, D)) {
                    boolean w = td1Var.w();
                    dy2 dy2Var = ob3.a;
                    if (!w) {
                        td1Var.n();
                    }
                    return dy2Var;
                }
                if (unsafe2.getObjectVolatile(td1Var, j) != objectVolatile) {
                    break;
                }
                this = td1Var;
            }
            this = td1Var;
        }
    }

    @Override // gve
    public final void a(jha jhaVar, int i) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                dld.b("invokeOnCancellation should be called at most once");
                return;
            }
            td1 td1Var = this;
            if (unsafe.compareAndSwapInt(td1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                td1Var.v(jhaVar);
                return;
            }
            this = td1Var;
        }
    }

    @Override // rd1
    public final dy2 b(Object obj, m15 m15Var) {
        return E(obj, m15Var);
    }

    @Override // qv3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof l28) {
                dld.b("Not completed");
                return;
            }
            if (objectVolatile instanceof ju2) {
                return;
            }
            if (objectVolatile instanceof hu2) {
                hu2 hu2Var = (hu2) objectVolatile;
                if (hu2Var.e != null) {
                    dld.b("Must be called at most once");
                    return;
                }
                hu2 a = hu2.a(hu2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = cz.a;
                    td1 td1Var2 = this;
                    if (unsafe2.compareAndSwapObject(td1Var2, n, objectVolatile, a)) {
                        pd1 pd1Var = hu2Var.b;
                        if (pd1Var != null) {
                            td1Var2.j(pd1Var, cancellationException);
                        }
                        m15 m15Var = hu2Var.c;
                        if (m15Var != null) {
                            td1Var2.k(m15Var, cancellationException, hu2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(td1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        td1Var = td1Var2;
                        break;
                    }
                    this = td1Var2;
                }
            } else {
                td1 td1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                hu2 hu2Var2 = new hu2(objectVolatile, (pd1) null, (m15) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    hu2 hu2Var3 = hu2Var2;
                    Unsafe unsafe3 = cz.a;
                    td1Var = td1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(td1Var, n, objectVolatile, hu2Var3);
                    hu2Var2 = hu2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(td1Var, j) != objectVolatile) {
                        break;
                    } else {
                        td1Var3 = td1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = td1Var;
        }
    }

    @Override // qv3
    public final p13 d() {
        return this.d;
    }

    @Override // rd1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // qv3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // qv3
    public final Object g(Object obj) {
        return obj instanceof hu2 ? ((hu2) obj).a : obj;
    }

    @Override // m23
    public final m23 getCallerFrame() {
        p13 p13Var = this.d;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    @Override // p13
    public final c23 getContext() {
        return this.e;
    }

    @Override // qv3
    public final Object i() {
        return r();
    }

    public final void j(pd1 pd1Var, Throwable th) {
        try {
            pd1Var.a(th);
        } catch (Throwable th2) {
            bng.a(this.e, new ku2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(m15 m15Var, Throwable th, Object obj) {
        c23 c23Var = this.e;
        try {
            m15Var.a(th, obj, c23Var);
        } catch (Throwable th2) {
            bng.a(c23Var, new ku2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(jha jhaVar, Throwable th) {
        c23 c23Var = this.e;
        int intVolatile = cz.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            dld.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            jhaVar.h(intVolatile, c23Var);
        } catch (Throwable th2) {
            bng.a(c23Var, new ku2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        td1 td1Var;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof l28)) {
                return false;
            }
            vd1 vd1Var = new vd1(this, th, (objectVolatile instanceof pd1) || (objectVolatile instanceof jha));
            while (true) {
                Unsafe unsafe2 = cz.a;
                td1Var = this;
                if (unsafe2.compareAndSwapObject(td1Var, n, objectVolatile, vd1Var)) {
                    l28 l28Var = (l28) objectVolatile;
                    if (l28Var instanceof pd1) {
                        td1Var.j((pd1) objectVolatile, th);
                    } else if (l28Var instanceof jha) {
                        td1Var.l((jha) objectVolatile, th);
                    }
                    if (!td1Var.w()) {
                        td1Var.n();
                    }
                    td1Var.o(td1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(td1Var, j) != objectVolatile) {
                    break;
                }
                this = td1Var;
            }
            this = td1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = cz.a;
        long j = h;
        uv3 uv3Var = (uv3) unsafe.getObjectVolatile(this, j);
        if (uv3Var == null) {
            return;
        }
        uv3Var.dispose();
        unsafe.putObjectVolatile(this, j, k28.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    dld.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                p13 p13Var = this.d;
                if (!z && (p13Var instanceof ov3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        ov3 ov3Var = (ov3) p13Var;
                        f23 f23Var = ov3Var.d;
                        c23 context = ov3Var.e.getContext();
                        if (f23Var.e(context)) {
                            f23Var.d(context, this);
                            return;
                        }
                        ub4 a = zud.a();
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
                            yqg.a(this, p13Var, true);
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
                yqg.a(this, p13Var, z);
                return;
            }
            td1 td1Var = this;
            if (unsafe.compareAndSwapInt(td1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = td1Var;
            }
        }
    }

    public Throwable p(n86 n86Var) {
        return n86Var.getCancellationException();
    }

    public final Object q() {
        z76 z76Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = cz.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    dld.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof ju2) {
                    throw ((ju2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (z76Var = (z76) this.e.get(ju7.b)) == null || z76Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = z76Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            td1 td1Var = this;
            if (unsafe.compareAndSwapInt(td1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((uv3) unsafe.getObjectVolatile(td1Var, h)) == null) {
                    td1Var.t();
                }
                if (w) {
                    td1Var.z();
                }
                return l23.a;
            }
            this = td1Var;
        }
    }

    public final Object r() {
        return cz.a.getObjectVolatile(this, n);
    }

    @Override // p13
    public final void resumeWith(Object obj) {
        Throwable a = pv9.a(obj);
        if (a != null) {
            obj = new ju2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        uv3 t = t();
        if (t == null || (r() instanceof l28)) {
            return;
        }
        t.dispose();
        cz.a.putObjectVolatile(this, h, k28.a);
    }

    public final uv3 t() {
        z76 z76Var = (z76) this.e.get(ju7.b);
        if (z76Var == null) {
            return null;
        }
        uv3 c = xyg.c(z76Var, true, new dl2(this));
        while (true) {
            Unsafe unsafe = cz.a;
            long j = h;
            td1 td1Var = this;
            if (unsafe.compareAndSwapObject(td1Var, j, (Object) null, c) || unsafe.getObjectVolatile(td1Var, j) != null) {
                break;
            }
            this = td1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ie3.b(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof l28 ? "Active" : r instanceof vd1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(ie3.a(this));
        return sb.toString();
    }

    public final void u(w05 w05Var) {
        v(new od1(w05Var, (byte) 1));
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
    public final void v(l28 l28Var) {
        l28 l28Var2;
        td1 td1Var;
        td1 td1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = cz.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = cz.a;
                    td1 td1Var3 = this;
                    l28 l28Var3 = l28Var;
                    td1Var = td1Var3;
                    l28Var2 = l28Var3;
                    if (!unsafe3.compareAndSwapObject(td1Var3, n, objectVolatile, l28Var3)) {
                        if (unsafe3.getObjectVolatile(td1Var, j) != objectVolatile) {
                            break;
                        }
                        this = td1Var;
                        l28Var = l28Var2;
                    } else {
                        return;
                    }
                }
            } else {
                l28Var2 = l28Var;
                td1Var = this;
                if ((objectVolatile instanceof pd1) || (objectVolatile instanceof jha)) {
                    break;
                }
                if (objectVolatile instanceof ju2) {
                    ju2 ju2Var = (ju2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ju2Var, ju2.b, 0, 1)) {
                        x(l28Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof vd1) {
                        Throwable th = ju2Var.a;
                        if (l28Var2 instanceof pd1) {
                            td1Var.j((pd1) l28Var2, th);
                            return;
                        } else {
                            td1Var.l((jha) l28Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof hu2) {
                    hu2 hu2Var = (hu2) objectVolatile;
                    if (hu2Var.b != null) {
                        x(l28Var2, objectVolatile);
                        throw null;
                    }
                    if (l28Var2 instanceof jha) {
                        return;
                    }
                    pd1 pd1Var = (pd1) l28Var2;
                    Throwable th2 = hu2Var.e;
                    if (th2 != null) {
                        td1Var.j(pd1Var, th2);
                        return;
                    }
                    hu2 a = hu2.a(hu2Var, pd1Var, null, 29);
                    do {
                        unsafe = cz.a;
                        if (unsafe.compareAndSwapObject(td1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(td1Var, j) == objectVolatile);
                } else {
                    if (l28Var2 instanceof jha) {
                        return;
                    }
                    hu2 hu2Var2 = new hu2(objectVolatile, (pd1) l28Var2, (m15) null, (CancellationException) null, 28);
                    while (true) {
                        hu2 hu2Var3 = hu2Var2;
                        Unsafe unsafe4 = cz.a;
                        td1Var2 = td1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(td1Var2, n, objectVolatile, hu2Var3);
                        hu2Var2 = hu2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(td1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            td1Var = td1Var2;
                        }
                    }
                    this = td1Var2;
                    l28Var = l28Var2;
                }
            }
            td1Var2 = td1Var;
            this = td1Var2;
            l28Var = l28Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return cz.a.getObjectVolatile((ov3) this.d, ov3.n) != null;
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
        td1 td1Var;
        Unsafe unsafe;
        p13 p13Var = this.d;
        Throwable th = null;
        ov3 ov3Var = p13Var instanceof ov3 ? (ov3) p13Var : null;
        if (ov3Var == null) {
            return;
        }
        long j = ov3.n;
        loop0: while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(ov3Var, j);
            dy2 dy2Var = ace.b;
            if (objectVolatile != dy2Var) {
                td1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ye5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = cz.a;
                    if (unsafe.compareAndSwapObject(ov3Var, ov3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(ov3Var, j) == objectVolatile);
                po6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = cz.a;
                td1 td1Var2 = this;
                td1Var = td1Var2;
                if (unsafe2.compareAndSwapObject(ov3Var, ov3.n, dy2Var, td1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(ov3Var, j) != dy2Var) {
                    break;
                } else {
                    this = td1Var;
                }
            }
            this = td1Var;
        }
    }
}
