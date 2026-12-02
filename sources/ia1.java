// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ia1 extends b4 {
    public final /* synthetic */ ja1 n;

    public ia1(ja1 ja1Var) {
        this.n = ja1Var;
    }

    @Override // b4
    public final String i() {
        ha1 ha1Var = (ha1) this.n.a.get();
        if (ha1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ha1Var.a + "]";
    }
}
