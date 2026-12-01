// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
