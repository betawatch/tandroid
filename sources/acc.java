// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class acc extends cx9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public acc(fy2 fy2Var, sy2 sy2Var) {
        super(fy2Var, sy2Var.get(r0) == null ? sy2Var.plus(r0) : sy2Var);
        bcc bccVar = bcc.a;
        this.f = new ThreadLocal();
        if (fy2Var.getContext().get(yk2.b) instanceof vy2) {
            return;
        }
        Object c = lld.c(sy2Var, null);
        lld.a(sy2Var, c);
        T(sy2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(sy2 sy2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new a08(sy2Var, obj));
    }

    @Override // cx9, ox5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            a08 a08Var = (a08) this.f.get();
            if (a08Var != null) {
                lld.a((sy2) a08Var.a, a08Var.b);
            }
            this.f.remove();
        }
        Object a = r1e.a(obj);
        fy2 fy2Var = this.e;
        sy2 context = fy2Var.getContext();
        Object c = lld.c(context, null);
        acc c2 = c != lld.a ? wge.c(fy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                lld.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                lld.a(context, c);
            }
            throw th;
        }
    }
}
