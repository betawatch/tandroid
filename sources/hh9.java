// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hh9 extends ex5 {
    public final fx5 e;

    public hh9(fx5 fx5Var) {
        this.e = fx5Var;
    }

    @Override // ex5
    public final boolean k() {
        return false;
    }

    @Override // ex5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof er2;
        fx5 fx5Var = this.e;
        if (z) {
            fx5Var.resumeWith(w0f.a(((er2) v).a));
        } else {
            fx5Var.resumeWith(mid.a(v));
        }
    }
}
