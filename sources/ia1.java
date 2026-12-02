// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
