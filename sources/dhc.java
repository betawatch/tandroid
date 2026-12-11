// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dhc extends x1a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dhc(dz2 dz2Var, qz2 qz2Var) {
        super(dz2Var, qz2Var.get(r0) == null ? qz2Var.plus(r0) : qz2Var);
        ehc ehcVar = ehc.a;
        this.f = new ThreadLocal();
        if (dz2Var.getContext().get(pl2.b) instanceof tz2) {
            return;
        }
        Object c = crd.c(qz2Var, null);
        crd.a(qz2Var, c);
        T(qz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(qz2 qz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new b58(qz2Var, obj));
    }

    @Override // x1a, h16
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            b58 b58Var = (b58) this.f.get();
            if (b58Var != null) {
                crd.a((qz2) b58Var.a, b58Var.b);
            }
            this.f.remove();
        }
        Object a = s7e.a(obj);
        dz2 dz2Var = this.e;
        qz2 context = dz2Var.getContext();
        Object c = crd.c(context, null);
        dhc c2 = c != crd.a ? ume.c(dz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                crd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                crd.a(context, c);
            }
            throw th;
        }
    }
}
