// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ide extends fca {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ide(p13 p13Var, c23 c23Var) {
        super(p13Var, c23Var.get(r0) == null ? c23Var.plus(r0) : c23Var);
        jde jdeVar = jde.a;
        this.f = new ThreadLocal();
        if (p13Var.getContext().get(sr5.a) instanceof f23) {
            return;
        }
        Object c = opf.c(c23Var, null);
        opf.a(c23Var, c);
        T(c23Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(c23 c23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new ge8(c23Var, obj));
    }

    @Override // fca, n86
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            ge8 ge8Var = (ge8) this.f.get();
            if (ge8Var != null) {
                opf.a((c23) ge8Var.a, ge8Var.b);
            }
            this.f.remove();
        }
        Object a = hlg.a(obj);
        p13 p13Var = this.e;
        c23 context = p13Var.getContext();
        Object c = opf.c(context, null);
        ide c2 = c != opf.a ? lmg.c(p13Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                opf.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                opf.a(context, c);
            }
            throw th;
        }
    }
}
