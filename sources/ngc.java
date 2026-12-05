// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ngc extends a1a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ngc(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var, jz2Var.get(r0) == null ? jz2Var.plus(r0) : jz2Var);
        ogc ogcVar = ogc.a;
        this.f = new ThreadLocal();
        if (wy2Var.getContext().get(gl2.b) instanceof mz2) {
            return;
        }
        Object c = mqd.c(jz2Var, null);
        mqd.a(jz2Var, c);
        T(jz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(jz2 jz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new y38(jz2Var, obj));
    }

    @Override // a1a, a06
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            y38 y38Var = (y38) this.f.get();
            if (y38Var != null) {
                mqd.a((jz2) y38Var.a, y38Var.b);
            }
            this.f.remove();
        }
        Object a = b7e.a(obj);
        wy2 wy2Var = this.e;
        jz2 context = wy2Var.getContext();
        Object c = mqd.c(context, null);
        ngc c2 = c != mqd.a ? dme.c(wy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                mqd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                mqd.a(context, c);
            }
            throw th;
        }
    }
}
