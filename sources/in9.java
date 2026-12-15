// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class in9 extends v16 {
    public final w16 e;

    public in9(w16 w16Var) {
        this.e = w16Var;
    }

    @Override // v16
    public final boolean k() {
        return false;
    }

    @Override // v16
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof js2;
        w16 w16Var = this.e;
        if (z) {
            w16Var.resumeWith(a9f.a(((js2) v).a));
        } else {
            w16Var.resumeWith(eqd.a(v));
        }
    }
}
