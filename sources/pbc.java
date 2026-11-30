// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pbc extends sw9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pbc(ix2 ix2Var, vx2 vx2Var) {
        super(ix2Var, vx2Var.get(r0) == null ? vx2Var.plus(r0) : vx2Var);
        qbc qbcVar = qbc.a;
        this.f = new ThreadLocal();
        if (ix2Var.getContext().get(zj2.b) instanceof yx2) {
            return;
        }
        Object c = ukd.c(vx2Var, null);
        ukd.a(vx2Var, c);
        T(vx2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(vx2 vx2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new oz7(vx2Var, obj));
    }

    @Override // sw9, tw5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            oz7 oz7Var = (oz7) this.f.get();
            if (oz7Var != null) {
                ukd.a((vx2) oz7Var.a, oz7Var.b);
            }
            this.f.remove();
        }
        Object a = m0e.a(obj);
        ix2 ix2Var = this.e;
        vx2 context = ix2Var.getContext();
        Object c = ukd.c(context, null);
        pbc c2 = c != ukd.a ? d7e.c(ix2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                ukd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                ukd.a(context, c);
            }
            throw th;
        }
    }
}
