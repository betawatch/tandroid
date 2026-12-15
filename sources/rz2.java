// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class rz2 extends yg0 {
    private final d03 _context;
    private transient qz2 intercepted;

    public rz2(qz2 qz2Var) {
        this(qz2Var, qz2Var != null ? qz2Var.getContext() : null);
    }

    @Override // qz2
    public d03 getContext() {
        d03 d03Var = this._context;
        d03Var.getClass();
        return d03Var;
    }

    public final qz2 intercepted() {
        qz2 qz2Var = this.intercepted;
        if (qz2Var != null) {
            return qz2Var;
        }
        g03 g03Var = (g03) getContext().get(bm2.b);
        qz2 xr3Var = g03Var != null ? new xr3(g03Var, this) : this;
        this.intercepted = xr3Var;
        return xr3Var;
    }

    @Override // yg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        qz2 qz2Var = this.intercepted;
        if (qz2Var != null && qz2Var != this) {
            b03 b03Var = getContext().get(bm2.b);
            b03Var.getClass();
            xr3 xr3Var = (xr3) qz2Var;
            do {
                unsafe = cy.a;
                j = xr3.n;
            } while (unsafe.getObjectVolatile(xr3Var, j) == vhc.b);
            Object objectVolatile = unsafe.getObjectVolatile(xr3Var, j);
            jc1 jc1Var = objectVolatile instanceof jc1 ? (jc1) objectVolatile : null;
            if (jc1Var != null) {
                jc1Var.n();
            }
        }
        this.intercepted = is2.b;
    }

    public rz2(qz2 qz2Var, d03 d03Var) {
        super(qz2Var);
        this._context = d03Var;
    }
}
