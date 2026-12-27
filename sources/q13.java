// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class q13 extends hi0 {
    private final c23 _context;
    private transient p13 intercepted;

    public q13(p13 p13Var) {
        this(p13Var, p13Var != null ? p13Var.getContext() : null);
    }

    @Override // p13
    public c23 getContext() {
        c23 c23Var = this._context;
        c23Var.getClass();
        return c23Var;
    }

    public final p13 intercepted() {
        p13 p13Var = this.intercepted;
        if (p13Var != null) {
            return p13Var;
        }
        f23 f23Var = (f23) getContext().get(sr5.a);
        p13 ov3Var = f23Var != null ? new ov3(f23Var, this) : this;
        this.intercepted = ov3Var;
        return ov3Var;
    }

    @Override // hi0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        p13 p13Var = this.intercepted;
        if (p13Var != null && p13Var != this) {
            a23 a23Var = getContext().get(sr5.a);
            a23Var.getClass();
            ov3 ov3Var = (ov3) p13Var;
            do {
                unsafe = cz.a;
                j = ov3.n;
            } while (unsafe.getObjectVolatile(ov3Var, j) == ace.b);
            Object objectVolatile = unsafe.getObjectVolatile(ov3Var, j);
            td1 td1Var = objectVolatile instanceof td1 ? (td1) objectVolatile : null;
            if (td1Var != null) {
                td1Var.n();
            }
        }
        this.intercepted = iu2.b;
    }

    public q13(p13 p13Var, c23 c23Var) {
        super(p13Var);
        this._context = c23Var;
    }
}
