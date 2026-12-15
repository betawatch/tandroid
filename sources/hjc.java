// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hjc extends j3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hjc(qz2 qz2Var, d03 d03Var) {
        super(qz2Var, d03Var.get(r0) == null ? d03Var.plus(r0) : d03Var);
        ijc ijcVar = ijc.a;
        this.f = new ThreadLocal();
        if (qz2Var.getContext().get(bm2.b) instanceof g03) {
            return;
        }
        Object c = itd.c(d03Var, null);
        itd.a(d03Var, c);
        T(d03Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(d03 d03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new i68(d03Var, obj));
    }

    @Override // j3a, i26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            i68 i68Var = (i68) this.f.get();
            if (i68Var != null) {
                itd.a((d03) i68Var.a, i68Var.b);
            }
            this.f.remove();
        }
        Object a = fae.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        Object c = itd.c(context, null);
        hjc c2 = c != itd.a ? hpe.c(qz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                itd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                itd.a(context, c);
            }
            throw th;
        }
    }
}
