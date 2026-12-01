// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ey2 extends ag0 {
    private final qy2 _context;
    private transient dy2 intercepted;

    public ey2(dy2 dy2Var) {
        this(dy2Var, dy2Var != null ? dy2Var.getContext() : null);
    }

    @Override // dy2
    public qy2 getContext() {
        qy2 qy2Var = this._context;
        qy2Var.getClass();
        return qy2Var;
    }

    public final dy2 intercepted() {
        dy2 dy2Var = this.intercepted;
        if (dy2Var != null) {
            return dy2Var;
        }
        ty2 ty2Var = (ty2) getContext().get(tk2.b);
        dy2 fq3Var = ty2Var != null ? new fq3(ty2Var, this) : this;
        this.intercepted = fq3Var;
        return fq3Var;
    }

    @Override // ag0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        dy2 dy2Var = this.intercepted;
        if (dy2Var != null && dy2Var != this) {
            oy2 oy2Var = getContext().get(tk2.b);
            oy2Var.getClass();
            fq3 fq3Var = (fq3) dy2Var;
            do {
                unsafe = dx.a;
                j = fq3.n;
            } while (unsafe.getObjectVolatile(fq3Var, j) == ucc.b);
            Object objectVolatile = unsafe.getObjectVolatile(fq3Var, j);
            jb1 jb1Var = objectVolatile instanceof jb1 ? (jb1) objectVolatile : null;
            if (jb1Var != null) {
                jb1Var.n();
            }
        }
        this.intercepted = ar2.b;
    }

    public ey2(dy2 dy2Var, qy2 qy2Var) {
        super(dy2Var);
        this._context = qy2Var;
    }
}
