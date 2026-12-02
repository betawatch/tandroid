// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
