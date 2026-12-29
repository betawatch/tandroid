// default package

import java.util.concurrent.CancellationException;
import org.telegram.tgnet.TLObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class mc1 extends qs3 implements kc1, tz2, npf {
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long h;
    public static final /* synthetic */ long n;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final wy2 d;
    public final jz2 e;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(mc1.class.getDeclaredField("_decisionAndIndex$volatile"));
        n = unsafe.objectFieldOffset(mc1.class.getDeclaredField("_state$volatile"));
        h = unsafe.objectFieldOffset(mc1.class.getDeclaredField("_parentHandle$volatile"));
    }

    public mc1(int i, wy2 wy2Var) {
        super(i);
        this.d = wy2Var;
        this.e = wy2Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = i9.a;
    }

    public static Object D(mw7 mw7Var, Object obj, int i, nx4 nx4Var) {
        if (obj instanceof vr2) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (nx4Var != null || (mw7Var instanceof ic1)) {
            return new tr2(obj, mw7Var instanceof ic1 ? (ic1) mw7Var : null, nx4Var, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(mw7 mw7Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + mw7Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, nx4 nx4Var) {
        B(obj, this.c, nx4Var);
    }

    public final void B(Object obj, int i, nx4 nx4Var) {
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw7)) {
                mc1 mc1Var2 = this;
                if (objectVolatile instanceof oc1) {
                    oc1 oc1Var = (oc1) objectVolatile;
                    if (unsafe.compareAndSwapInt(oc1Var, oc1.c, 0, 1)) {
                        if (nx4Var != null) {
                            mc1Var2.k(nx4Var, oc1Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                wa5.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object D = D((mw7) objectVolatile, obj, i, nx4Var);
            while (true) {
                Unsafe unsafe2 = ny.a;
                mc1Var = this;
                if (unsafe2.compareAndSwapObject(mc1Var, n, objectVolatile, D)) {
                    if (!mc1Var.w()) {
                        mc1Var.n();
                    }
                    mc1Var.o(i);
                    return;
                } else if (unsafe2.getObjectVolatile(mc1Var, j) != objectVolatile) {
                    break;
                } else {
                    this = mc1Var;
                }
            }
            this = mc1Var;
        }
    }

    public final void C(mz2 mz2Var) {
        wy2 wy2Var = this.d;
        os3 os3Var = wy2Var instanceof os3 ? (os3) wy2Var : null;
        B(a8f.a, (os3Var != null ? os3Var.d : null) == mz2Var ? 4 : this.c, null);
    }

    public final mv2 E(Object obj, nx4 nx4Var) {
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw7)) {
                return null;
            }
            Object D = D((mw7) objectVolatile, obj, this.c, nx4Var);
            while (true) {
                Unsafe unsafe2 = ny.a;
                mc1Var = this;
                if (unsafe2.compareAndSwapObject(mc1Var, n, objectVolatile, D)) {
                    boolean w = mc1Var.w();
                    mv2 mv2Var = s83.a;
                    if (!w) {
                        mc1Var.n();
                    }
                    return mv2Var;
                }
                if (unsafe2.getObjectVolatile(mc1Var, j) != objectVolatile) {
                    break;
                }
                this = mc1Var;
            }
            this = mc1Var;
        }
    }

    @Override // npf
    public final void a(k9a k9aVar, int i) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                rfe.b("invokeOnCancellation should be called at most once");
                return;
            }
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapInt(mc1Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                mc1Var.v(k9aVar);
                return;
            }
            this = mc1Var;
        }
    }

    @Override // kc1
    public final mv2 b(Object obj, nx4 nx4Var) {
        return E(obj, nx4Var);
    }

    @Override // qs3
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof mw7) {
                rfe.b("Not completed");
                return;
            }
            if (objectVolatile instanceof vr2) {
                return;
            }
            if (objectVolatile instanceof tr2) {
                tr2 tr2Var = (tr2) objectVolatile;
                if (tr2Var.e != null) {
                    rfe.b("Must be called at most once");
                    return;
                }
                tr2 a = tr2.a(tr2Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = ny.a;
                    mc1 mc1Var2 = this;
                    if (unsafe2.compareAndSwapObject(mc1Var2, n, objectVolatile, a)) {
                        ic1 ic1Var = tr2Var.b;
                        if (ic1Var != null) {
                            mc1Var2.j(ic1Var, cancellationException);
                        }
                        nx4 nx4Var = tr2Var.c;
                        if (nx4Var != null) {
                            mc1Var2.k(nx4Var, cancellationException, tr2Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(mc1Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        mc1Var = mc1Var2;
                        break;
                    }
                    this = mc1Var2;
                }
            } else {
                mc1 mc1Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                tr2 tr2Var2 = new tr2(objectVolatile, (ic1) null, (nx4) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    tr2 tr2Var3 = tr2Var2;
                    Unsafe unsafe3 = ny.a;
                    mc1Var = mc1Var3;
                    boolean compareAndSwapObject = unsafe3.compareAndSwapObject(mc1Var, n, objectVolatile, tr2Var3);
                    tr2Var2 = tr2Var3;
                    if (compareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(mc1Var, j) != objectVolatile) {
                        break;
                    } else {
                        mc1Var3 = mc1Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = mc1Var;
        }
    }

    @Override // qs3
    public final wy2 d() {
        return this.d;
    }

    @Override // kc1
    public final void e(Object obj) {
        o(this.c);
    }

    @Override // qs3
    public final Throwable f(Object obj) {
        Throwable f2 = super.f(obj);
        if (f2 != null) {
            return f2;
        }
        return null;
    }

    @Override // qs3
    public final Object g(Object obj) {
        return obj instanceof tr2 ? ((tr2) obj).a : obj;
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.d;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.e;
    }

    @Override // qs3
    public final Object i() {
        return r();
    }

    public final void j(ic1 ic1Var, Throwable th) {
        try {
            ic1Var.a(th);
        } catch (Throwable th2) {
            iih.a(this.e, new wr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(nx4 nx4Var, Throwable th, Object obj) {
        jz2 jz2Var = this.e;
        try {
            nx4Var.a(th, obj, jz2Var);
        } catch (Throwable th2) {
            iih.a(jz2Var, new wr2("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(k9a k9aVar, Throwable th) {
        jz2 jz2Var = this.e;
        int intVolatile = ny.a.getIntVolatile(this, f) & 536870911;
        if (intVolatile == 536870911) {
            rfe.b("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            k9aVar.h(intVolatile, jz2Var);
        } catch (Throwable th2) {
            iih.a(jz2Var, new wr2("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean m(Throwable th) {
        mc1 mc1Var;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = n;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof mw7)) {
                return false;
            }
            oc1 oc1Var = new oc1(this, th, (objectVolatile instanceof ic1) || (objectVolatile instanceof k9a));
            while (true) {
                Unsafe unsafe2 = ny.a;
                mc1Var = this;
                if (unsafe2.compareAndSwapObject(mc1Var, n, objectVolatile, oc1Var)) {
                    mw7 mw7Var = (mw7) objectVolatile;
                    if (mw7Var instanceof ic1) {
                        mc1Var.j((ic1) objectVolatile, th);
                    } else if (mw7Var instanceof k9a) {
                        mc1Var.l((k9a) objectVolatile, th);
                    }
                    if (!mc1Var.w()) {
                        mc1Var.n();
                    }
                    mc1Var.o(mc1Var.c);
                    return true;
                }
                if (unsafe2.getObjectVolatile(mc1Var, j) != objectVolatile) {
                    break;
                }
                this = mc1Var;
            }
            this = mc1Var;
        }
    }

    public final void n() {
        Unsafe unsafe = ny.a;
        long j = h;
        us3 us3Var = (us3) unsafe.getObjectVolatile(this, j);
        if (us3Var == null) {
            return;
        }
        us3Var.dispose();
        unsafe.putObjectVolatile(this, j, lw7.a);
    }

    public final void o(int i) {
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    rfe.b("Already resumed");
                    return;
                }
                boolean z = i == 4;
                wy2 wy2Var = this.d;
                if (!z && (wy2Var instanceof os3)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.c;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        os3 os3Var = (os3) wy2Var;
                        mz2 mz2Var = os3Var.d;
                        jz2 context = os3Var.e.getContext();
                        if (mz2Var.e(context)) {
                            mz2Var.d(context, this);
                            return;
                        }
                        g84 a = cpe.a();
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
                            olh.a(this, wy2Var, true);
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
                olh.a(this, wy2Var, z);
                return;
            }
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapInt(mc1Var, j, intVolatile, TLObject.FLAG_30 + (536870911 & intVolatile))) {
                return;
            } else {
                this = mc1Var;
            }
        }
    }

    public Throwable p(w26 w26Var) {
        return w26Var.getCancellationException();
    }

    public final Object q() {
        i26 i26Var;
        boolean w = w();
        while (true) {
            Unsafe unsafe = ny.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    rfe.b("Already suspended");
                    return null;
                }
                if (w) {
                    this.z();
                }
                Object r = this.r();
                if (r instanceof vr2) {
                    throw ((vr2) r).a;
                }
                int i2 = this.c;
                if ((i2 != 1 && i2 != 2) || (i26Var = (i26) this.e.get(lo7.b)) == null || i26Var.isActive()) {
                    return this.g(r);
                }
                CancellationException cancellationException = i26Var.getCancellationException();
                this.c(cancellationException);
                throw cancellationException;
            }
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapInt(mc1Var, j, intVolatile, TLObject.FLAG_29 + (536870911 & intVolatile))) {
                if (((us3) unsafe.getObjectVolatile(mc1Var, h)) == null) {
                    mc1Var.t();
                }
                if (w) {
                    mc1Var.z();
                }
                return sz2.a;
            }
            this = mc1Var;
        }
    }

    public final Object r() {
        return ny.a.getObjectVolatile(this, n);
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = co9.a(obj);
        if (a != null) {
            obj = new vr2(a, false);
        }
        B(obj, this.c, null);
    }

    public final void s() {
        us3 t = t();
        if (t == null || (r() instanceof mw7)) {
            return;
        }
        t.dispose();
        ny.a.putObjectVolatile(this, h, lw7.a);
    }

    public final us3 t() {
        i26 i26Var = (i26) this.e.get(lo7.b);
        if (i26Var == null) {
            return null;
        }
        us3 c = mth.c(i26Var, true, new ri2(this));
        while (true) {
            Unsafe unsafe = ny.a;
            long j = h;
            mc1 mc1Var = this;
            if (unsafe.compareAndSwapObject(mc1Var, j, (Object) null, c) || unsafe.getObjectVolatile(mc1Var, j) != null) {
                break;
            }
            this = mc1Var;
        }
        return c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(y());
        sb.append('(');
        sb.append(mb3.b(this.d));
        sb.append("){");
        Object r = r();
        sb.append(r instanceof mw7 ? "Active" : r instanceof oc1 ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(mb3.a(this));
        return sb.toString();
    }

    public final void u(xw4 xw4Var) {
        v(new hc1(xw4Var, (byte) 1));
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
    public final void v(mw7 mw7Var) {
        mw7 mw7Var2;
        mc1 mc1Var;
        mc1 mc1Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ny.a;
            long j = n;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof i9) {
                while (true) {
                    Unsafe unsafe3 = ny.a;
                    mc1 mc1Var3 = this;
                    mw7 mw7Var3 = mw7Var;
                    mc1Var = mc1Var3;
                    mw7Var2 = mw7Var3;
                    if (!unsafe3.compareAndSwapObject(mc1Var3, n, objectVolatile, mw7Var3)) {
                        if (unsafe3.getObjectVolatile(mc1Var, j) != objectVolatile) {
                            break;
                        }
                        this = mc1Var;
                        mw7Var = mw7Var2;
                    } else {
                        return;
                    }
                }
            } else {
                mw7Var2 = mw7Var;
                mc1Var = this;
                if ((objectVolatile instanceof ic1) || (objectVolatile instanceof k9a)) {
                    break;
                }
                if (objectVolatile instanceof vr2) {
                    vr2 vr2Var = (vr2) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(vr2Var, vr2.b, 0, 1)) {
                        x(mw7Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof oc1) {
                        Throwable th = vr2Var.a;
                        if (mw7Var2 instanceof ic1) {
                            mc1Var.j((ic1) mw7Var2, th);
                            return;
                        } else {
                            mc1Var.l((k9a) mw7Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof tr2) {
                    tr2 tr2Var = (tr2) objectVolatile;
                    if (tr2Var.b != null) {
                        x(mw7Var2, objectVolatile);
                        throw null;
                    }
                    if (mw7Var2 instanceof k9a) {
                        return;
                    }
                    ic1 ic1Var = (ic1) mw7Var2;
                    Throwable th2 = tr2Var.e;
                    if (th2 != null) {
                        mc1Var.j(ic1Var, th2);
                        return;
                    }
                    tr2 a = tr2.a(tr2Var, ic1Var, null, 29);
                    do {
                        unsafe = ny.a;
                        if (unsafe.compareAndSwapObject(mc1Var, n, objectVolatile, a)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(mc1Var, j) == objectVolatile);
                } else {
                    if (mw7Var2 instanceof k9a) {
                        return;
                    }
                    tr2 tr2Var2 = new tr2(objectVolatile, (ic1) mw7Var2, (nx4) null, (CancellationException) null, 28);
                    while (true) {
                        tr2 tr2Var3 = tr2Var2;
                        Unsafe unsafe4 = ny.a;
                        mc1Var2 = mc1Var;
                        boolean compareAndSwapObject = unsafe4.compareAndSwapObject(mc1Var2, n, objectVolatile, tr2Var3);
                        tr2Var2 = tr2Var3;
                        if (compareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(mc1Var2, j) != objectVolatile) {
                            break;
                        } else {
                            mc1Var = mc1Var2;
                        }
                    }
                    this = mc1Var2;
                    mw7Var = mw7Var2;
                }
            }
            mc1Var2 = mc1Var;
            this = mc1Var2;
            mw7Var = mw7Var2;
        }
    }

    public final boolean w() {
        if (this.c == 2) {
            return ny.a.getObjectVolatile((os3) this.d, os3.n) != null;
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
        mc1 mc1Var;
        Unsafe unsafe;
        wy2 wy2Var = this.d;
        Throwable th = null;
        os3 os3Var = wy2Var instanceof os3 ? (os3) wy2Var : null;
        if (os3Var == null) {
            return;
        }
        long j = os3.n;
        loop0: while (true) {
            Object objectVolatile = ny.a.getObjectVolatile(os3Var, j);
            mv2 mv2Var = k6f.b;
            if (objectVolatile != mv2Var) {
                mc1Var = this;
                if (!(objectVolatile instanceof Throwable)) {
                    wa5.j(objectVolatile, "Inconsistent state ");
                    return;
                }
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(os3Var, os3.n, objectVolatile, (Object) null)) {
                        th = (Throwable) objectVolatile;
                    }
                } while (unsafe.getObjectVolatile(os3Var, j) == objectVolatile);
                ej6.j("Failed requirement.");
                return;
            }
            while (true) {
                Unsafe unsafe2 = ny.a;
                mc1 mc1Var2 = this;
                mc1Var = mc1Var2;
                if (unsafe2.compareAndSwapObject(os3Var, os3.n, mv2Var, mc1Var2)) {
                    break loop0;
                } else if (unsafe2.getObjectVolatile(os3Var, j) != mv2Var) {
                    break;
                } else {
                    this = mc1Var;
                }
            }
            this = mc1Var;
        }
    }
}
