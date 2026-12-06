// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class bc1 extends hr3 implements zb1, yz2, nwc {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final bz2 d;
    public final oz2 e;

    static {
        Unsafe unsafe = wx.a;
        f = unsafe.objectFieldOffset(bc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(bc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(bc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public bc1(int i, bz2 bz2Var) {
        super(i);
        this.d = bz2Var;
        this.e = bz2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = j9.a;
    }

    public static Object D(ht7 ht7Var, Object obj, int i, qv4 qv4Var) {
        if (obj instanceof tr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (qv4Var != null || (ht7Var instanceof xb1)) {
            return new rr2(obj, ht7Var instanceof xb1 ? (xb1) ht7Var : null, qv4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(ht7 ht7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + ht7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, qv4 qv4Var) {
        B(obj, this.c, qv4Var);
    }

    public final void B(Object obj, int i, qv4 qv4Var) {
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ht7)) {
                bc1 bc1Var2 = this;
                if (objectVolatile instanceof dc1) {
                    dc1 dc1Var = (dc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(dc1Var, dc1.c, 0, 1)) {
                        if (qv4Var != null) {
                            bc1Var2.k(qv4Var, dc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                ka5.i(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((ht7) objectVolatile, obj, i, qv4Var);
            while (true) {
                Unsafe unsafe2 = wx.a;
                bc1Var = this;
                if (unsafe2.compareAndSwapObject(bc1Var, n, objectVolatile, D)) {
                    if (!bc1Var.w()) {
                        bc1Var.n();
                    }
                    bc1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(bc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = bc1Var;
                }
            }
            this = bc1Var;
        }
    }

    public final void C(rz2 rz2Var) {
        bz2 bz2Var = this.d;
        fr3 fr3Var = bz2Var instanceof fr3 ? (fr3) bz2Var : null;
        B(chc.a, (fr3Var != null ? fr3Var.d : null) == rz2Var ? 4 : this.c, null);
    }

    public final xu5 E(Object obj, qv4 qv4Var) {
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ht7)) {
                return null;
            }
            Object D = D((ht7) objectVolatile, obj, this.c, qv4Var);
            while (true) {
                Unsafe unsafe2 = wx.a;
                bc1Var = this;
                if (unsafe2.compareAndSwapObject(bc1Var, n, objectVolatile, D)) {
                    boolean w = bc1Var.w();
                    xu5 xu5Var = q73.a;
                    if (!w) {
                        bc1Var.n();
                    }
                    return xu5Var;
                }
                if (unsafe2.getObjectVolatile(bc1Var, j) != objectVolatile) {
                    break;
                }
                this = bc1Var;
            }
            this = bc1Var;
        }
    }

    @Override // nwc
    public final void a(k6a k6aVar, int i) {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                fpb.c("invokeOnCancellation should be called at most once");
                return;
            }
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapInt(bc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                bc1Var.v(k6aVar);
                return;
            }
            this = bc1Var;
        }
    }

    @Override // zb1
    public final xu5 b(Object obj, qv4 qv4Var) {
        return E(obj, qv4Var);
    }

    @Override // hr3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof ht7) {
                fpb.c("Not completed");
                return;
            }
            if (objectVolatile instanceof tr2) {
                return;
            }
            if (objectVolatile instanceof rr2) {
                rr2 rr2Var = (rr2) objectVolatile;
                if (rr2Var.e != null) {
                    fpb.c("Must be called at most once");
                    return;
                }
                rr2 a = rr2.a(rr2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = wx.a;
                    bc1 bc1Var2 = this;
                    if (unsafe2.compareAndSwapObject(bc1Var2, n, objectVolatile, a)) {
                        xb1 xb1Var = rr2Var.b;
                        if (xb1Var != null) {
                            bc1Var2.j(xb1Var, cancellationException);
                        }
                        qv4 qv4Var = rr2Var.c;
                        if (qv4Var != null) {
                            bc1Var2.k(qv4Var, cancellationException, rr2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(bc1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        bc1Var = bc1Var2;
                        break;
                    }
                    this = bc1Var2;
                }
            } else {
                bc1 bc1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                rr2 rr2Var2 = new rr2(objectVolatile, (xb1) null, (qv4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    rr2 rr2Var3 = rr2Var2;
                    Unsafe unsafe3 = wx.a;
                    bc1Var = bc1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(bc1Var, n, objectVolatile, rr2Var3);
                    rr2Var2 = rr2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(bc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        bc1Var3 = bc1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = bc1Var;
        }
    }

    @Override // hr3
    public final bz2 d() {
        return this.d;
    }

    @Override // zb1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // hr3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // hr3
    public final Object g(Object obj) {
        return obj instanceof rr2 ? ((rr2) obj).a : obj;
    }

    @Override // yz2
    public final yz2 getCallerFrame() {
        bz2 bz2Var = this.d;
        if (bz2Var instanceof yz2) {
            return (yz2) bz2Var;
        }
        return null;
    }

    @Override // bz2
    public final oz2 getContext() {
        return this.e;
    }

    @Override // hr3
    public final Object i() {
        return r();
    }

    public final void j(xb1 xb1Var, Throwable th) {
        try {
            xb1Var.a(th);
        } catch (Throwable th2) {
            ume.a(this.e, new ur2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(qv4 qv4Var, Throwable th, Object obj) {
        oz2 oz2Var = this.e;
        try {
            qv4Var.a(th, obj, oz2Var);
        } catch (Throwable th2) {
            ume.a(oz2Var, new ur2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(k6a k6aVar, Throwable th) {
        oz2 oz2Var = this.e;
        int intVolatile = wx.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            fpb.c("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            k6aVar.h(intVolatile, oz2Var);
        } catch (Throwable th2) {
            ume.a(oz2Var, new ur2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        bc1 bc1Var;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof ht7)) {
                return false;
            }
            dc1 dc1Var = new dc1(this, th, (objectVolatile instanceof xb1) || (objectVolatile instanceof k6a));
            while (true) {
                Unsafe unsafe2 = wx.a;
                bc1Var = this;
                if (unsafe2.compareAndSwapObject(bc1Var, n, objectVolatile, dc1Var)) {
                    ht7 ht7Var = (ht7) objectVolatile;
                    if (ht7Var instanceof xb1) {
                        bc1Var.j((xb1) objectVolatile, th);
                    } else if (ht7Var instanceof k6a) {
                        bc1Var.l((k6a) objectVolatile, th);
                    }
                    if (!bc1Var.w()) {
                        bc1Var.n();
                    }
                    bc1Var.o(bc1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(bc1Var, j) != objectVolatile) {
                    break;
                }
                this = bc1Var;
            }
            this = bc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = wx.a;
        long j = h;
        lr3 lr3Var = (lr3) unsafe.getObjectVolatile(this, j);
        if (lr3Var == null) {
            return;
        }
        lr3Var.dispose();
        unsafe.putObjectVolatile(this, j, gt7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    fpb.c("Already resumed");
                    return;
                }
                boolean z = i == 4;
                bz2 bz2Var = this.d;
                if (!z && (bz2Var instanceof fr3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        fr3 fr3Var = (fr3) bz2Var;
                        rz2 rz2Var = fr3Var.d;
                        oz2 context = fr3Var.e.getContext();
                        if (rz2Var.d(context)) {
                            rz2Var.c(context, this);
                            return;
                        }
                        e74 a = xyb.a();
                        if (a.c >= 4294967296L) {
                            ct ctVar = a.e;
                            if (ctVar == null) {
                                ctVar = new ct();
                                a.e = ctVar;
                            }
                            ctVar.addLast(this);
                            return;
                        }
                        a.g(true);
                        try {
                            nre.a(this, bz2Var, true);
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
                nre.a(this, bz2Var, z);
                return;
            }
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapInt(bc1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = bc1Var;
            }
        }
    }

    public Throwable p(f06 f06Var) {
        return f06Var.getCancellationException();
    }

    public final Object q() {
        rz5 rz5Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = wx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    fpb.c("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof tr2) {
                    throw ((tr2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (rz5Var = (rz5) this.e.get(zj5.c)) == null || rz5Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = rz5Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapInt(bc1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((lr3) unsafe.getObjectVolatile(bc1Var, h)) == null) {
                    bc1Var.t();
                }
                if (w) {
                    bc1Var.z();
                }
                return xz2.a;
            }
            this = bc1Var;
        }
    }

    public final Object r() {
        return wx.a.getObjectVolatile(this, n);
    }

    @Override // bz2
    public final void resumeWith(Object obj) {
        Throwable a = jl9.a(obj);
        if (a != null) {
            obj = new tr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        lr3 t = t();
        if (t == null || (r() instanceof ht7)) {
            return;
        }
        t.dispose();
        wx.a.putObjectVolatile(this, h, gt7.a);
    }

    public final lr3 t() {
        rz5 rz5Var = (rz5) this.e.get(zj5.c);
        if (rz5Var == null) {
            return null;
        }
        lr3 c = xye.c(rz5Var, true, new qi2(this));
        while (true) {
            Unsafe unsafe = wx.a;
            long j = h;
            bc1 bc1Var = this;
            if (unsafe.compareAndSwapObject(bc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(bc1Var, j) != null) {
                break;
            }
            this = bc1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(pb3.d(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof ht7 ? "Active" : r instanceof dc1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(pb3.a(this));
        return sb.toString();
    }

    public final void u(av4 av4Var) {
        v(new wb1(av4Var, (byte) 1));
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
    public final void v(ht7 ht7Var) {
        ht7 ht7Var2;
        bc1 bc1Var;
        bc1 bc1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = wx.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof j9) {
                while (true) {
                    Unsafe unsafe3 = wx.a;
                    bc1 bc1Var3 = this;
                    ht7 ht7Var3 = ht7Var;
                    bc1Var = bc1Var3;
                    ht7Var2 = ht7Var3;
                    if (!unsafe3.compareAndSwapObject(bc1Var3, n, objectVolatile, ht7Var3)) {
                        if (unsafe3.getObjectVolatile(bc1Var, j) != objectVolatile) {
                            break;
                        }
                        this = bc1Var;
                        ht7Var = ht7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                ht7Var2 = ht7Var;
                bc1Var = this;
                if ((objectVolatile instanceof xb1) || (objectVolatile instanceof k6a)) {
                    break;
                }
                if (objectVolatile instanceof tr2) {
                    tr2 tr2Var = (tr2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(tr2Var, tr2.b, 0, 1)) {
                        x(ht7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof dc1) {
                        Throwable th = tr2Var.a;
                        if (ht7Var2 instanceof xb1) {
                            bc1Var.j((xb1) ht7Var2, th);
                            return;
                        } else {
                            bc1Var.l((k6a) ht7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof rr2) {
                    rr2 rr2Var = (rr2) objectVolatile;
                    if (rr2Var.b != null) {
                        x(ht7Var2, objectVolatile);
                        throw null;
                    }
                    if (ht7Var2 instanceof k6a) {
                        return;
                    }
                    xb1 xb1Var = (xb1) ht7Var2;
                    Throwable th2 = rr2Var.e;
                    if (th2 != null) {
                        bc1Var.j(xb1Var, th2);
                        return;
                    }
                    rr2 a = rr2.a(rr2Var, xb1Var, null, 29);
                    do {
                        unsafe = wx.a;
                        if (unsafe.compareAndSwapObject(bc1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(bc1Var, j) == objectVolatile);
                } else {
                    if (ht7Var2 instanceof k6a) {
                        return;
                    }
                    rr2 rr2Var2 = new rr2(objectVolatile, (xb1) ht7Var2, (qv4) null, (CancellationException) null, 28);
                    while (true) {
                        rr2 rr2Var3 = rr2Var2;
                        Unsafe unsafe4 = wx.a;
                        bc1Var2 = bc1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(bc1Var2, n, objectVolatile, rr2Var3);
                        rr2Var2 = rr2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(bc1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            bc1Var = bc1Var2;
                        }
                    }
                    this = bc1Var2;
                    ht7Var = ht7Var2;
                }
            }
            bc1Var2 = bc1Var;
            this = bc1Var2;
            ht7Var = ht7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return wx.a.getObjectVolatile((fr3) this.d, fr3.n) != null;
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
        bc1 bc1Var;
        Unsafe unsafe;
        bz2 bz2Var = this.d;
        Throwable th = null;
        fr3 fr3Var = bz2Var instanceof fr3 ? (fr3) bz2Var : null;
        if (fr3Var == null) {
            return;
        }
        long j = fr3.n;
        loop0: while (true) {
            Object objectVolatile = wx.a.getObjectVolatile(fr3Var, j);
            xu5 xu5Var = nfc.b;
            if (objectVolatile != xu5Var) {
                bc1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    ka5.i(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = wx.a;
                    if (unsafe.compareAndSwapObject(fr3Var, fr3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(fr3Var, j) == objectVolatile);
                eg6.i("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = wx.a;
                bc1 bc1Var2 = this;
                bc1Var = bc1Var2;
                if (unsafe2.compareAndSwapObject(fr3Var, fr3.n, xu5Var, bc1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(fr3Var, j) != xu5Var) {
                    break;
                } else {
                    this = bc1Var;
                }
            }
            this = bc1Var;
        }
    }
}
