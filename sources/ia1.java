// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
