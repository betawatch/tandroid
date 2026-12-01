// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ij9 extends ky5 {
    public final ly5 e;

    public ij9(ly5 ly5Var) {
        this.e = ly5Var;
    }

    @Override // ky5
    public final boolean k() {
        return false;
    }

    @Override // ky5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof br2;
        ly5 ly5Var = this.e;
        if (z) {
            ly5Var.resumeWith(m3f.a(((br2) v).a));
        } else {
            ly5Var.resumeWith(wkd.a(v));
        }
    }
}
