// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class gy2 extends qg0 {
    private final sy2 _context;
    private transient fy2 intercepted;

    public gy2(fy2 fy2Var) {
        this(fy2Var, fy2Var != null ? fy2Var.getContext() : null);
    }

    @Override // fy2
    public sy2 getContext() {
        sy2 sy2Var = this._context;
        sy2Var.getClass();
        return sy2Var;
    }

    public final fy2 intercepted() {
        fy2 fy2Var = this.intercepted;
        if (fy2Var != null) {
            return fy2Var;
        }
        vy2 vy2Var = (vy2) getContext().get(yk2.b);
        fy2 fq3Var = vy2Var != null ? new fq3(vy2Var, this) : this;
        this.intercepted = fq3Var;
        return fq3Var;
    }

    @Override // qg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        fy2 fy2Var = this.intercepted;
        if (fy2Var != null && fy2Var != this) {
            qy2 qy2Var = getContext().get(yk2.b);
            qy2Var.getClass();
            fq3 fq3Var = (fq3) fy2Var;
            do {
                unsafe = fy.a;
                j = fq3.n;
            } while (unsafe.getObjectVolatile(fq3Var, j) == tac.b);
            Object objectVolatile = unsafe.getObjectVolatile(fq3Var, j);
            xb1 xb1Var = objectVolatile instanceof xb1 ? (xb1) objectVolatile : null;
            if (xb1Var != null) {
                xb1Var.n();
            }
        }
        this.intercepted = dr2.b;
    }

    public gy2(fy2 fy2Var, sy2 sy2Var) {
        super(fy2Var);
        this._context = sy2Var;
    }
}
