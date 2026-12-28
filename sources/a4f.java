// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class a4f extends n2a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a4f(uy2 uy2Var, hz2 hz2Var) {
        super(uy2Var, hz2Var.get(r0) == null ? hz2Var.plus(r0) : hz2Var);
        b4f b4fVar = b4f.a;
        this.f = new ThreadLocal();
        if (uy2Var.getContext().get(dm5.b) instanceof kz2) {
            return;
        }
        Object c = wfg.c(hz2Var, null);
        wfg.a(hz2Var, c);
        T(hz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(hz2 hz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new m68(hz2Var, obj));
    }

    @Override // n2a, v26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            m68 m68Var = (m68) this.f.get();
            if (m68Var != null) {
                wfg.a((hz2) m68Var.a, m68Var.b);
            }
            this.f.remove();
        }
        Object a = sch.a(obj);
        uy2 uy2Var = this.e;
        hz2 context = uy2Var.getContext();
        Object c = wfg.c(context, null);
        a4f c2 = c != wfg.a ? xdh.c(uy2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                wfg.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                wfg.a(context, c);
            }
            throw th;
        }
    }
}
