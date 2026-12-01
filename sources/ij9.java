// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ij9 extends ly5 {
    public final my5 e;

    public ij9(my5 my5Var) {
        this.e = my5Var;
    }

    @Override // ly5
    public final boolean k() {
        return false;
    }

    @Override // ly5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof br2;
        my5 my5Var = this.e;
        if (z) {
            my5Var.resumeWith(l3f.a(((br2) v).a));
        } else {
            my5Var.resumeWith(vkd.a(v));
        }
    }
}
