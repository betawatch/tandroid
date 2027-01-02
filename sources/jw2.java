// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jw2 extends hh0 {
    private final uw2 _context;
    private transient iw2 intercepted;

    public jw2(iw2 iw2Var) {
        this(iw2Var, iw2Var != null ? iw2Var.getContext() : null);
    }

    @Override // iw2
    public uw2 getContext() {
        uw2 uw2Var = this._context;
        uw2Var.getClass();
        return uw2Var;
    }

    public final iw2 intercepted() {
        iw2 iw2Var = this.intercepted;
        if (iw2Var != null) {
            return iw2Var;
        }
        xw2 xw2Var = (xw2) getContext().get(fh5.b);
        iw2 pp3Var = xw2Var != null ? new pp3(xw2Var, this) : this;
        this.intercepted = pp3Var;
        return pp3Var;
    }

    @Override // hh0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        iw2 iw2Var = this.intercepted;
        if (iw2Var != null && iw2Var != this) {
            sw2 sw2Var = getContext().get(fh5.b);
            sw2Var.getClass();
            pp3 pp3Var = (pp3) iw2Var;
            do {
                unsafe = iy.a;
                j = pp3.n;
            } while (unsafe.getObjectVolatile(pp3Var, j) == p18.b);
            Object objectVolatile = unsafe.getObjectVolatile(pp3Var, j);
            rb1 rb1Var = objectVolatile instanceof rb1 ? (rb1) objectVolatile : null;
            if (rb1Var != null) {
                rb1Var.n();
            }
        }
        this.intercepted = ip2.b;
    }

    public jw2(iw2 iw2Var, uw2 uw2Var) {
        super(iw2Var);
        this._context = uw2Var;
    }
}
