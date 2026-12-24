// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class euc extends nca {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public euc(x13 x13Var, k23 k23Var) {
        super(x13Var, k23Var.get(r0) == null ? k23Var.plus(r0) : k23Var);
        fuc fucVar = fuc.a;
        this.f = new ThreadLocal();
        if (x13Var.getContext().get(bs5.a) instanceof n23) {
            return;
        }
        Object c = g6e.c(k23Var, null);
        g6e.a(k23Var, c);
        T(k23Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(k23 k23Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new le8(k23Var, obj));
    }

    @Override // nca, v86
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            le8 le8Var = (le8) this.f.get();
            if (le8Var != null) {
                g6e.a((k23) le8Var.a, le8Var.b);
            }
            this.f.remove();
        }
        Object a = v1f.a(obj);
        x13 x13Var = this.e;
        k23 context = x13Var.getContext();
        Object c = g6e.c(context, null);
        euc c2 = c != g6e.a ? z2f.c(x13Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                g6e.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                g6e.a(context, c);
            }
            throw th;
        }
    }
}
