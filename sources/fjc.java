// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fjc extends h3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fjc(qz2 qz2Var, d03 d03Var) {
        super(qz2Var, d03Var.get(r0) == null ? d03Var.plus(r0) : d03Var);
        gjc gjcVar = gjc.a;
        this.f = new ThreadLocal();
        if (qz2Var.getContext().get(bm2.b) instanceof g03) {
            return;
        }
        Object c = gtd.c(d03Var, null);
        gtd.a(d03Var, c);
        T(d03Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(d03 d03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new g68(d03Var, obj));
    }

    @Override // h3a, g26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            g68 g68Var = (g68) this.f.get();
            if (g68Var != null) {
                gtd.a((d03) g68Var.a, g68Var.b);
            }
            this.f.remove();
        }
        Object a = dae.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        Object c = gtd.c(context, null);
        fjc c2 = c != gtd.a ? fpe.c(qz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                gtd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                gtd.a(context, c);
            }
            throw th;
        }
    }
}
