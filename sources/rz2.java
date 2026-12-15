// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        qz2 yr3Var = g03Var != null ? new yr3(g03Var, this) : this;
        this.intercepted = yr3Var;
        return yr3Var;
    }

    @Override // yg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        qz2 qz2Var = this.intercepted;
        if (qz2Var != null && qz2Var != this) {
            b03 b03Var = getContext().get(bm2.b);
            b03Var.getClass();
            yr3 yr3Var = (yr3) qz2Var;
            do {
                unsafe = cy.a;
                j = yr3.n;
            } while (unsafe.getObjectVolatile(yr3Var, j) == zhc.b);
            Object objectVolatile = unsafe.getObjectVolatile(yr3Var, j);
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
