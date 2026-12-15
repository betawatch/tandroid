// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class djc extends g3a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public djc(qz2 qz2Var, d03 d03Var) {
        super(qz2Var, d03Var.get(r0) == null ? d03Var.plus(r0) : d03Var);
        ejc ejcVar = ejc.a;
        this.f = new ThreadLocal();
        if (qz2Var.getContext().get(bm2.b) instanceof g03) {
            return;
        }
        Object c = etd.c(d03Var, null);
        etd.a(d03Var, c);
        T(d03Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(d03 d03Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new f68(d03Var, obj));
    }

    @Override // g3a, f26
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            f68 f68Var = (f68) this.f.get();
            if (f68Var != null) {
                etd.a((d03) f68Var.a, f68Var.b);
            }
            this.f.remove();
        }
        Object a = bae.a(obj);
        qz2 qz2Var = this.e;
        d03 context = qz2Var.getContext();
        Object c = etd.c(context, null);
        djc c2 = c != etd.a ? dpe.c(qz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                etd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                etd.a(context, c);
            }
            throw th;
        }
    }
}
