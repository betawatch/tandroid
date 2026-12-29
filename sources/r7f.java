// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class r7f extends i4a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r7f(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var, jz2Var.get(r0) == null ? jz2Var.plus(r0) : jz2Var);
        s7f s7fVar = s7f.a;
        this.f = new ThreadLocal();
        if (wy2Var.getContext().get(fm5.b) instanceof mz2) {
            return;
        }
        Object c = ojg.c(jz2Var, null);
        ojg.a(jz2Var, c);
        T(jz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(jz2 jz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new e88(jz2Var, obj));
    }

    @Override // i4a, w26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            e88 e88Var = (e88) this.f.get();
            if (e88Var != null) {
                ojg.a((jz2) e88Var.a, e88Var.b);
            }
            this.f.remove();
        }
        Object a = ggh.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        Object c = ojg.c(context, null);
        r7f c2 = c != ojg.a ? qhh.c(wy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                ojg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                ojg.a(context, c);
            }
            throw th;
        }
    }
}
