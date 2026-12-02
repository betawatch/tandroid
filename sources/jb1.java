// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class jb1 extends gq3 implements hb1, az2, wtc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final dy2 d;
    public final qy2 e;

    static {
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(jb1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(jb1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(jb1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public jb1(int i, dy2 dy2Var) {
        super(i);
        this.d = dy2Var;
        this.e = dy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = h9.a;
    }

    public static Object D(xq7 xq7Var, Object obj, int i, iu4 iu4Var) {
        if (obj instanceof br2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (iu4Var != null || (xq7Var instanceof fb1)) {
            return new zq2(obj, xq7Var instanceof fb1 ? (fb1) xq7Var : null, iu4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(xq7 xq7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + xq7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, iu4 iu4Var) {
        B(obj, this.c, iu4Var);
    }

    public final void B(Object obj, int i, iu4 iu4Var) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xq7)) {
                jb1 jb1Var2 = this;
                if (objectVolatile instanceof lb1) {
                    lb1 lb1Var = (lb1) objectVolatile;
                    if (unsafe.compareAndSwapInt(lb1Var, lb1.c, 0, 1)) {
                        if (iu4Var != null) {
                            jb1Var2.k(iu4Var, lb1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                a95.h(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((xq7) objectVolatile, obj, i, iu4Var);
            while (true) {
                Unsafe unsafe2 = dx.a;
                jb1Var = this;
                if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, D)) {
                    if (!jb1Var.w()) {
                        jb1Var.n();
                    }
                    jb1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(jb1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = jb1Var;
                }
            }
            this = jb1Var;
        }
    }

    public final void C(ty2 ty2Var) {
        dy2 dy2Var = this.d;
        eq3 eq3Var = dy2Var instanceof eq3 ? (eq3) dy2Var : null;
        B(lec.a, (eq3Var != null ? eq3Var.d : null) == ty2Var ? 4 : this.c, null);
    }

    public final yd3 E(Object obj, iu4 iu4Var) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xq7)) {
                return null;
            }
            Object D = D((xq7) objectVolatile, obj, this.c, iu4Var);
            while (true) {
                Unsafe unsafe2 = dx.a;
                jb1Var = this;
                if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, D)) {
                    boolean w = jb1Var.w();
                    yd3 yd3Var = t63.a;
                    if (!w) {
                        jb1Var.n();
                    }
                    return yd3Var;
                }
                if (unsafe2.getObjectVolatile(jb1Var, j) != objectVolatile) {
                    break;
                }
                this = jb1Var;
            }
            this = jb1Var;
        }
    }

    @Override // wtc
    public final void a(c4a c4aVar, int i) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                rmb.g("invokeOnCancellation should be called at most once");
                return;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                jb1Var.v(c4aVar);
                return;
            }
            this = jb1Var;
        }
    }

    @Override // hb1
    public final yd3 b(Object obj, iu4 iu4Var) {
        return E(obj, iu4Var);
    }

    @Override // gq3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof xq7) {
                rmb.g("Not completed");
                return;
            }
            if (objectVolatile instanceof br2) {
                return;
            }
            if (objectVolatile instanceof zq2) {
                zq2 zq2Var = (zq2) objectVolatile;
                if (zq2Var.e != null) {
                    rmb.g("Must be called at most once");
                    return;
                }
                zq2 a = zq2.a(zq2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = dx.a;
                    jb1 jb1Var2 = this;
                    if (unsafe2.compareAndSwapObject(jb1Var2, n, objectVolatile, a)) {
                        fb1 fb1Var = zq2Var.b;
                        if (fb1Var != null) {
                            jb1Var2.j(fb1Var, cancellationException);
                        }
                        iu4 iu4Var = zq2Var.c;
                        if (iu4Var != null) {
                            jb1Var2.k(iu4Var, cancellationException, zq2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(jb1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        jb1Var = jb1Var2;
                        break;
                    }
                    this = jb1Var2;
                }
            } else {
                jb1 jb1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                zq2 zq2Var2 = new zq2(objectVolatile, (fb1) null, (iu4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    zq2 zq2Var3 = zq2Var2;
                    Unsafe unsafe3 = dx.a;
                    jb1Var = jb1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(jb1Var, n, objectVolatile, zq2Var3);
                    zq2Var2 = zq2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(jb1Var, j) != objectVolatile) {
                        break;
                    } else {
                        jb1Var3 = jb1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = jb1Var;
        }
    }

    @Override // gq3
    public final dy2 d() {
        return this.d;
    }

    @Override // hb1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // gq3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // gq3
    public final Object g(Object obj) {
        return obj instanceof zq2 ? ((zq2) obj).a : obj;
    }

    @Override // az2
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.d;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    @Override // dy2
    public final qy2 getContext() {
        return this.e;
    }

    @Override // gq3
    public final Object i() {
        return r();
    }

    public final void j(fb1 fb1Var, Throwable th) {
        try {
            fb1Var.a(th);
        } catch (Throwable th2) {
            bke.a(this.e, new cr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(iu4 iu4Var, Throwable th, Object obj) {
        qy2 qy2Var = this.e;
        try {
            iu4Var.a(th, obj, qy2Var);
        } catch (Throwable th2) {
            bke.a(qy2Var, new cr2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(c4a c4aVar, Throwable th) {
        qy2 qy2Var = this.e;
        int intVolatile = dx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            rmb.g("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            c4aVar.h(intVolatile, qy2Var);
        } catch (Throwable th2) {
            bke.a(qy2Var, new cr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        jb1 jb1Var;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof xq7)) {
                return false;
            }
            lb1 lb1Var = new lb1(this, th, (objectVolatile instanceof fb1) || (objectVolatile instanceof c4a));
            while (true) {
                Unsafe unsafe2 = dx.a;
                jb1Var = this;
                if (unsafe2.compareAndSwapObject(jb1Var, n, objectVolatile, lb1Var)) {
                    xq7 xq7Var = (xq7) objectVolatile;
                    if (xq7Var instanceof fb1) {
                        jb1Var.j((fb1) objectVolatile, th);
                    } else if (xq7Var instanceof c4a) {
                        jb1Var.l((c4a) objectVolatile, th);
                    }
                    if (!jb1Var.w()) {
                        jb1Var.n();
                    }
                    jb1Var.o(jb1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(jb1Var, j) != objectVolatile) {
                    break;
                }
                this = jb1Var;
            }
            this = jb1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = dx.a;
        long j = h;
        kq3 kq3Var = (kq3) unsafe.getObjectVolatile(this, j);
        if (kq3Var == null) {
            return;
        }
        kq3Var.dispose();
        unsafe.putObjectVolatile(this, j, wq7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    rmb.g("Already resumed");
                    return;
                }
                boolean z = i == 4;
                dy2 dy2Var = this.d;
                if (!z && (dy2Var instanceof eq3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        eq3 eq3Var = (eq3) dy2Var;
                        ty2 ty2Var = eq3Var.d;
                        qy2 context = eq3Var.e.getContext();
                        if (ty2Var.d(context)) {
                            ty2Var.c(context, this);
                            return;
                        }
                        f64 a = hwb.a();
                        if (a.c >= 4294967296L) {
                            js jsVar = a.e;
                            if (jsVar == null) {
                                jsVar = new js();
                                a.e = jsVar;
                            }
                            jsVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            uoe.a(this, dy2Var, true);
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
                uoe.a(this, dy2Var, z);
                return;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = jb1Var;
            }
        }
    }

    public Throwable p(uy5 uy5Var) {
        return uy5Var.getCancellationException();
    }

    public final Object q() {
        gy5 gy5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    rmb.g("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof br2) {
                    throw ((br2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (gy5Var = (gy5) this.e.get(pi5.c)) == null || gy5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = gy5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapInt(jb1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((kq3) unsafe.getObjectVolatile(jb1Var, h)) == null) {
                    jb1Var.t();
                }
                if (w) {
                    jb1Var.z();
                }
                return zy2.a;
            }
            this = jb1Var;
        }
    }

    public final Object r() {
        return dx.a.getObjectVolatile(this, n);
    }

    @Override // dy2
    public final void resumeWith(Object obj) {
        Throwable a = cj9.a(obj);
        if (a != null) {
            obj = new br2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        kq3 t = t();
        if (t == null || (r() instanceof xq7)) {
            return;
        }
        t.dispose();
        dx.a.putObjectVolatile(this, h, wq7.a);
    }

    public final kq3 t() {
        gy5 gy5Var = (gy5) this.e.get(pi5.c);
        if (gy5Var == null) {
            return null;
        }
        kq3 c = fwe.c(gy5Var, true, new yh2(this));
        while (true) {
            Unsafe unsafe = dx.a;
            long j = h;
            jb1 jb1Var = this;
            if (unsafe.compareAndSwapObject(jb1Var, j, (Object) null, c) || unsafe.getObjectVolatile(jb1Var, j) != null) {
                break;
            }
            this = jb1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(ra3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof xq7 ? "Active" : r instanceof lb1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(ra3.a(this));
        return sb.toString();
    }

    public final void u(st4 st4Var) {
        v(new eb1(st4Var, (byte) 1));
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
    public final void v(xq7 xq7Var) {
        xq7 xq7Var2;
        jb1 jb1Var;
        jb1 jb1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = dx.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof h9) {
                while (true) {
                    Unsafe unsafe3 = dx.a;
                    jb1 jb1Var3 = this;
                    xq7 xq7Var3 = xq7Var;
                    jb1Var = jb1Var3;
                    xq7Var2 = xq7Var3;
                    if (!unsafe3.compareAndSwapObject(jb1Var3, n, objectVolatile, xq7Var3)) {
                        if (unsafe3.getObjectVolatile(jb1Var, j) != objectVolatile) {
                            break;
                        }
                        this = jb1Var;
                        xq7Var = xq7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                xq7Var2 = xq7Var;
                jb1Var = this;
                if ((objectVolatile instanceof fb1) || (objectVolatile instanceof c4a)) {
                    break;
                }
                if (objectVolatile instanceof br2) {
                    br2 br2Var = (br2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(br2Var, br2.b, 0, 1)) {
                        x(xq7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof lb1) {
                        Throwable th = br2Var.a;
                        if (xq7Var2 instanceof fb1) {
                            jb1Var.j((fb1) xq7Var2, th);
                            return;
                        } else {
                            jb1Var.l((c4a) xq7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof zq2) {
                    zq2 zq2Var = (zq2) objectVolatile;
                    if (zq2Var.b != null) {
                        x(xq7Var2, objectVolatile);
                        throw null;
                    }
                    if (xq7Var2 instanceof c4a) {
                        return;
                    }
                    fb1 fb1Var = (fb1) xq7Var2;
                    Throwable th2 = zq2Var.e;
                    if (th2 != null) {
                        jb1Var.j(fb1Var, th2);
                        return;
                    }
                    zq2 a = zq2.a(zq2Var, fb1Var, null, 29);
                    do {
                        unsafe = dx.a;
                        if (unsafe.compareAndSwapObject(jb1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(jb1Var, j) == objectVolatile);
                } else {
                    if (xq7Var2 instanceof c4a) {
                        return;
                    }
                    zq2 zq2Var2 = new zq2(objectVolatile, (fb1) xq7Var2, (iu4) null, (CancellationException) null, 28);
                    while (true) {
                        zq2 zq2Var3 = zq2Var2;
                        Unsafe unsafe4 = dx.a;
                        jb1Var2 = jb1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(jb1Var2, n, objectVolatile, zq2Var3);
                        zq2Var2 = zq2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(jb1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            jb1Var = jb1Var2;
                        }
                    }
                    this = jb1Var2;
                    xq7Var = xq7Var2;
                }
            }
            jb1Var2 = jb1Var;
            this = jb1Var2;
            xq7Var = xq7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return dx.a.getObjectVolatile((eq3) this.d, eq3.n) != null;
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
        jb1 jb1Var;
        Unsafe unsafe;
        dy2 dy2Var = this.d;
        Throwable th = null;
        eq3 eq3Var = dy2Var instanceof eq3 ? (eq3) dy2Var : null;
        if (eq3Var == null) {
            return;
        }
        long j = eq3.n;
        loop0: while (true) {
            Object objectVolatile = dx.a.getObjectVolatile(eq3Var, j);
            yd3 yd3Var = wcc.b;
            if (objectVolatile != yd3Var) {
                jb1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    a95.h(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = dx.a;
                    if (unsafe.compareAndSwapObject(eq3Var, eq3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(eq3Var, j) == objectVolatile);
                te6.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = dx.a;
                jb1 jb1Var2 = this;
                jb1Var = jb1Var2;
                if (unsafe2.compareAndSwapObject(eq3Var, eq3.n, yd3Var, jb1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(eq3Var, j) != yd3Var) {
                    break;
                } else {
                    this = jb1Var;
                }
            }
            this = jb1Var;
        }
    }
}
