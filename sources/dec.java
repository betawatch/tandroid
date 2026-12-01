// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class dec extends dz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dec(dy2 dy2Var, qy2 qy2Var) {
        super(dy2Var, qy2Var.get(r0) == null ? qy2Var.plus(r0) : qy2Var);
        eec eecVar = eec.a;
        this.f = new ThreadLocal();
        if (dy2Var.getContext().get(tk2.b) instanceof ty2) {
            return;
        }
        Object c = xnd.c(qy2Var, null);
        xnd.a(qy2Var, c);
        T(qy2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(qy2 qy2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new a28(qy2Var, obj));
    }

    @Override // dz9, uy5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            a28 a28Var = (a28) this.f.get();
            if (a28Var != null) {
                xnd.a((qy2) a28Var.a, a28Var.b);
            }
            this.f.remove();
        }
        Object a = n4e.a(obj);
        dy2 dy2Var = this.e;
        qy2 context = dy2Var.getContext();
        Object c = xnd.c(context, null);
        dec c2 = c != xnd.a ? qje.c(dy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                xnd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                xnd.a(context, c);
            }
            throw th;
        }
    }
}
