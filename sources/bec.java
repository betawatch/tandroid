// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bec extends cz9 {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bec(dy2 dy2Var, qy2 qy2Var) {
        super(dy2Var, qy2Var.get(r0) == null ? qy2Var.plus(r0) : qy2Var);
        cec cecVar = cec.a;
        this.f = new ThreadLocal();
        if (dy2Var.getContext().get(tk2.b) instanceof ty2) {
            return;
        }
        Object c = wnd.c(qy2Var, null);
        wnd.a(qy2Var, c);
        T(qy2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(qy2 qy2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new z18(qy2Var, obj));
    }

    @Override // cz9, vy5
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            z18 z18Var = (z18) this.f.get();
            if (z18Var != null) {
                wnd.a((qy2) z18Var.a, z18Var.b);
            }
            this.f.remove();
        }
        Object a = m4e.a(obj);
        dy2 dy2Var = this.e;
        qy2 context = dy2Var.getContext();
        Object c = wnd.c(context, null);
        bec c2 = c != wnd.a ? pje.c(dy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                wnd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                wnd.a(context, c);
            }
            throw th;
        }
    }
}
