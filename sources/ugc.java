// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ugc extends l1a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ugc(bz2 bz2Var, oz2 oz2Var) {
        super(bz2Var, oz2Var.get(r0) == null ? oz2Var.plus(r0) : oz2Var);
        vgc vgcVar = vgc.a;
        this.f = new ThreadLocal();
        if (bz2Var.getContext().get(ll2.b) instanceof rz2) {
            return;
        }
        Object c = qqd.c(oz2Var, null);
        qqd.a(oz2Var, c);
        T(oz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(oz2 oz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new e48(oz2Var, obj));
    }

    @Override // l1a, f06
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            e48 e48Var = (e48) this.f.get();
            if (e48Var != null) {
                qqd.a((oz2) e48Var.a, e48Var.b);
            }
            this.f.remove();
        }
        Object a = g7e.a(obj);
        bz2 bz2Var = this.e;
        oz2 context = bz2Var.getContext();
        Object c = qqd.c(context, null);
        ugc c2 = c != qqd.a ? jme.c(bz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                qqd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                qqd.a(context, c);
            }
            throw th;
        }
    }
}
