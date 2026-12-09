// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ohc extends g2a {
    public final ThreadLocal f;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ohc(gz2 gz2Var, tz2 tz2Var) {
        super(gz2Var, tz2Var.get(r0) == null ? tz2Var.plus(r0) : tz2Var);
        phc phcVar = phc.a;
        this.f = new ThreadLocal();
        if (gz2Var.getContext().get(pl2.b) instanceof wz2) {
            return;
        }
        Object c = jrd.c(tz2Var, null);
        jrd.a(tz2Var, c);
        T(tz2Var, c);
    }

    public final boolean S() {
        boolean z = this.threadLocalIsSet && this.f.get() == null;
        this.f.remove();
        return !z;
    }

    public final void T(tz2 tz2Var, Object obj) {
        this.threadLocalIsSet = true;
        this.f.set(new m58(tz2Var, obj));
    }

    @Override // g2a, j16
    public final void g(Object obj) {
        if (this.threadLocalIsSet) {
            m58 m58Var = (m58) this.f.get();
            if (m58Var != null) {
                jrd.a((tz2) m58Var.a, m58Var.b);
            }
            this.f.remove();
        }
        Object a = z7e.a(obj);
        gz2 gz2Var = this.e;
        tz2 context = gz2Var.getContext();
        Object c = jrd.c(context, null);
        ohc c2 = c != jrd.a ? cne.c(gz2Var, context, c) : null;
        try {
            this.e.resumeWith(a);
            if (c2 == null || c2.S()) {
                jrd.a(context, c);
            }
        } catch (Throwable th) {
            if (c2 == null || c2.S()) {
                jrd.a(context, c);
            }
            throw th;
        }
    }
}
