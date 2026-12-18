// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class ad1 extends pu3 implements yc1, s13, n9d {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final v03 d;
    public final i13 e;

    static {
        Unsafe unsafe = ey.a;
        f = unsafe.objectFieldOffset(ad1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(ad1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(ad1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public ad1(int i, v03 v03Var) {
        super(i);
        this.d = v03Var;
        this.e = v03Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = k9.a;
    }

    public static Object D(c18 c18Var, Object obj, int i, n05 n05Var) {
        if (obj instanceof ot2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (n05Var != null || (c18Var instanceof wc1)) {
            return new mt2(obj, c18Var instanceof wc1 ? (wc1) c18Var : null, n05Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(c18 c18Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + c18Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, n05 n05Var) {
        B(obj, this.c, n05Var);
    }

    public final void B(Object obj, int i, n05 n05Var) {
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c18)) {
                ad1 ad1Var2 = this;
                if (objectVolatile instanceof cd1) {
                    cd1 cd1Var = (cd1) objectVolatile;
                    if (unsafe.compareAndSwapInt(cd1Var, cd1.c, 0, 1)) {
                        if (n05Var != null) {
                            ad1Var2.k(n05Var, cd1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                wd5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((c18) objectVolatile, obj, i, n05Var);
            while (true) {
                Unsafe unsafe2 = ey.a;
                ad1Var = this;
                if (unsafe2.compareAndSwapObject(ad1Var, n, objectVolatile, D)) {
                    if (!ad1Var.w()) {
                        ad1Var.n();
                    }
                    ad1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(ad1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = ad1Var;
                }
            }
            this = ad1Var;
        }
    }

    public final void C(l13 l13Var) {
        v03 v03Var = this.d;
        nu3 nu3Var = v03Var instanceof nu3 ? (nu3) v03Var : null;
        B(fsc.a, (nu3Var != null ? nu3Var.d : null) == l13Var ? 4 : this.c, null);
    }

    public final cv3 E(Object obj, n05 n05Var) {
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c18)) {
                return null;
            }
            Object D = D((c18) objectVolatile, obj, this.c, n05Var);
            while (true) {
                Unsafe unsafe2 = ey.a;
                ad1Var = this;
                if (unsafe2.compareAndSwapObject(ad1Var, n, objectVolatile, D)) {
                    boolean w = ad1Var.w();
                    cv3 cv3Var = l93.a;
                    if (!w) {
                        ad1Var.n();
                    }
                    return cv3Var;
                }
                if (unsafe2.getObjectVolatile(ad1Var, j) != objectVolatile) {
                    break;
                }
                this = ad1Var;
            }
            this = ad1Var;
        }
    }

    @Override // n9d
    public final void a(bga bgaVar, int i) {
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                wzb.b("invokeOnCancellation should be called at most once");
                return;
            }
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapInt(ad1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                ad1Var.v(bgaVar);
                return;
            }
            this = ad1Var;
        }
    }

    @Override // yc1
    public final cv3 b(Object obj, n05 n05Var) {
        return E(obj, n05Var);
    }

    @Override // pu3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof c18) {
                wzb.b("Not completed");
                return;
            }
            if (objectVolatile instanceof ot2) {
                return;
            }
            if (objectVolatile instanceof mt2) {
                mt2 mt2Var = (mt2) objectVolatile;
                if (mt2Var.e != null) {
                    wzb.b("Must be called at most once");
                    return;
                }
                mt2 a = mt2.a(mt2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ey.a;
                    ad1 ad1Var2 = this;
                    if (unsafe2.compareAndSwapObject(ad1Var2, n, objectVolatile, a)) {
                        wc1 wc1Var = mt2Var.b;
                        if (wc1Var != null) {
                            ad1Var2.j(wc1Var, cancellationException);
                        }
                        n05 n05Var = mt2Var.c;
                        if (n05Var != null) {
                            ad1Var2.k(n05Var, cancellationException, mt2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(ad1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        ad1Var = ad1Var2;
                        break;
                    }
                    this = ad1Var2;
                }
            } else {
                ad1 ad1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                mt2 mt2Var2 = new mt2(objectVolatile, (wc1) null, (n05) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    mt2 mt2Var3 = mt2Var2;
                    Unsafe unsafe3 = ey.a;
                    ad1Var = ad1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(ad1Var, n, objectVolatile, mt2Var3);
                    mt2Var2 = mt2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(ad1Var, j) != objectVolatile) {
                        break;
                    } else {
                        ad1Var3 = ad1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = ad1Var;
        }
    }

    @Override // pu3
    public final v03 d() {
        return this.d;
    }

    @Override // yc1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // pu3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // pu3
    public final Object g(Object obj) {
        return obj instanceof mt2 ? ((mt2) obj).a : obj;
    }

    @Override // s13
    public final s13 getCallerFrame() {
        v03 v03Var = this.d;
        if (v03Var instanceof s13) {
            return (s13) v03Var;
        }
        return null;
    }

    @Override // v03
    public final i13 getContext() {
        return this.e;
    }

    @Override // pu3
    public final Object i() {
        return r();
    }

    public final void j(wc1 wc1Var, Throwable th) {
        try {
            wc1Var.a(th);
        } catch (Throwable th2) {
            c1f.a(this.e, new pt2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(n05 n05Var, Throwable th, Object obj) {
        i13 i13Var = this.e;
        try {
            n05Var.a(th, obj, i13Var);
        } catch (Throwable th2) {
            c1f.a(i13Var, new pt2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(bga bgaVar, Throwable th) {
        i13 i13Var = this.e;
        int intVolatile = ey.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            wzb.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            bgaVar.h(intVolatile, i13Var);
        } catch (Throwable th2) {
            c1f.a(i13Var, new pt2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        ad1 ad1Var;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof c18)) {
                return false;
            }
            cd1 cd1Var = new cd1(this, th, (objectVolatile instanceof wc1) || (objectVolatile instanceof bga));
            while (true) {
                Unsafe unsafe2 = ey.a;
                ad1Var = this;
                if (unsafe2.compareAndSwapObject(ad1Var, n, objectVolatile, cd1Var)) {
                    c18 c18Var = (c18) objectVolatile;
                    if (c18Var instanceof wc1) {
                        ad1Var.j((wc1) objectVolatile, th);
                    } else if (c18Var instanceof bga) {
                        ad1Var.l((bga) objectVolatile, th);
                    }
                    if (!ad1Var.w()) {
                        ad1Var.n();
                    }
                    ad1Var.o(ad1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(ad1Var, j) != objectVolatile) {
                    break;
                }
                this = ad1Var;
            }
            this = ad1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ey.a;
        long j = h;
        tu3 tu3Var = (tu3) unsafe.getObjectVolatile(this, j);
        if (tu3Var == null) {
            return;
        }
        tu3Var.dispose();
        unsafe.putObjectVolatile(this, j, b18.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    wzb.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                v03 v03Var = this.d;
                if (!z && (v03Var instanceof nu3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        nu3 nu3Var = (nu3) v03Var;
                        l13 l13Var = nu3Var.d;
                        i13 context = nu3Var.e.getContext();
                        if (l13Var.d(context)) {
                            l13Var.c(context, this);
                            return;
                        }
                        ua4 a = t9c.a();
                        if (a.c >= 4294967296L) {
                            lt ltVar = a.e;
                            if (ltVar == null) {
                                ltVar = new lt();
                                a.e = ltVar;
                            }
                            ltVar.addLast(this);
                            return;
                        }
                        a.i(true);
                        try {
                            b5f.a(this, v03Var, true);
                            do {
                            } while (a.l());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                b5f.a(this, v03Var, z);
                return;
            }
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapInt(ad1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = ad1Var;
            }
        }
    }

    public Throwable p(n76 n76Var) {
        return n76Var.getCancellationException();
    }

    public final Object q() {
        z66 z66Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ey.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    wzb.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof ot2) {
                    throw ((ot2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (z66Var = (z66) this.e.get(bt7.b)) == null || z66Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = z66Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapInt(ad1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((tu3) unsafe.getObjectVolatile(ad1Var, h)) == null) {
                    ad1Var.t();
                }
                if (w) {
                    ad1Var.z();
                }
                return r13.a;
            }
            this = ad1Var;
        }
    }

    public final Object r() {
        return ey.a.getObjectVolatile(this, n);
    }

    @Override // v03
    public final void resumeWith(Object obj) {
        Throwable a = du9.a(obj);
        if (a != null) {
            obj = new ot2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        tu3 t = t();
        if (t == null || (r() instanceof c18)) {
            return;
        }
        t.dispose();
        ey.a.putObjectVolatile(this, h, b18.a);
    }

    public final tu3 t() {
        z66 z66Var = (z66) this.e.get(bt7.b);
        if (z66Var == null) {
            return null;
        }
        tu3 c = ddf.c(z66Var, true, new jk2(this));
        while (true) {
            Unsafe unsafe = ey.a;
            long j = h;
            ad1 ad1Var = this;
            if (unsafe.compareAndSwapObject(ad1Var, j, (Object) null, c) || unsafe.getObjectVolatile(ad1Var, j) != null) {
                break;
            }
            this = ad1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(md3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof c18 ? "Active" : r instanceof cd1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(md3.a(this));
        return sb.toString();
    }

    public final void u(xz4 xz4Var) {
        v(new vc1(xz4Var, (byte) 1));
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
    public final void v(c18 c18Var) {
        c18 c18Var2;
        ad1 ad1Var;
        ad1 ad1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ey.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof k9) {
                while (true) {
                    Unsafe unsafe3 = ey.a;
                    ad1 ad1Var3 = this;
                    c18 c18Var3 = c18Var;
                    ad1Var = ad1Var3;
                    c18Var2 = c18Var3;
                    if (!unsafe3.compareAndSwapObject(ad1Var3, n, objectVolatile, c18Var3)) {
                        if (unsafe3.getObjectVolatile(ad1Var, j) != objectVolatile) {
                            break;
                        }
                        this = ad1Var;
                        c18Var = c18Var2;
                    } else {
                        return;
                    }
                }
            } else {
                c18Var2 = c18Var;
                ad1Var = this;
                if ((objectVolatile instanceof wc1) || (objectVolatile instanceof bga)) {
                    break;
                }
                if (objectVolatile instanceof ot2) {
                    ot2 ot2Var = (ot2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ot2Var, ot2.b, 0, 1)) {
                        x(c18Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof cd1) {
                        Throwable th = ot2Var.a;
                        if (c18Var2 instanceof wc1) {
                            ad1Var.j((wc1) c18Var2, th);
                            return;
                        } else {
                            ad1Var.l((bga) c18Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof mt2) {
                    mt2 mt2Var = (mt2) objectVolatile;
                    if (mt2Var.b != null) {
                        x(c18Var2, objectVolatile);
                        throw null;
                    }
                    if (c18Var2 instanceof bga) {
                        return;
                    }
                    wc1 wc1Var = (wc1) c18Var2;
                    Throwable th2 = mt2Var.e;
                    if (th2 != null) {
                        ad1Var.j(wc1Var, th2);
                        return;
                    }
                    mt2 a = mt2.a(mt2Var, wc1Var, null, 29);
                    do {
                        unsafe = ey.a;
                        if (unsafe.compareAndSwapObject(ad1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(ad1Var, j) == objectVolatile);
                } else {
                    if (c18Var2 instanceof bga) {
                        return;
                    }
                    mt2 mt2Var2 = new mt2(objectVolatile, (wc1) c18Var2, (n05) null, (CancellationException) null, 28);
                    while (true) {
                        mt2 mt2Var3 = mt2Var2;
                        Unsafe unsafe4 = ey.a;
                        ad1Var2 = ad1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(ad1Var2, n, objectVolatile, mt2Var3);
                        mt2Var2 = mt2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(ad1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            ad1Var = ad1Var2;
                        }
                    }
                    this = ad1Var2;
                    c18Var = c18Var2;
                }
            }
            ad1Var2 = ad1Var;
            this = ad1Var2;
            c18Var = c18Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ey.a.getObjectVolatile((nu3) this.d, nu3.n) != null;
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
        ad1 ad1Var;
        Unsafe unsafe;
        v03 v03Var = this.d;
        Throwable th = null;
        nu3 nu3Var = v03Var instanceof nu3 ? (nu3) v03Var : null;
        if (nu3Var == null) {
            return;
        }
        long j = nu3.n;
        loop0: while (true) {
            Object objectVolatile = ey.a.getObjectVolatile(nu3Var, j);
            cv3 cv3Var = hd8.b;
            if (objectVolatile != cv3Var) {
                ad1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    wd5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ey.a;
                    if (unsafe.compareAndSwapObject(nu3Var, nu3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(nu3Var, j) == objectVolatile);
                nn6.k("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ey.a;
                ad1 ad1Var2 = this;
                ad1Var = ad1Var2;
                if (unsafe2.compareAndSwapObject(nu3Var, nu3.n, cv3Var, ad1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(nu3Var, j) != cv3Var) {
                    break;
                } else {
                    this = ad1Var;
                }
            }
            this = ad1Var;
        }
    }
}
