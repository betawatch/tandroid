// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ua1 extends b4 {
    public final /* synthetic */ va1 n;

    public ua1(va1 va1Var) {
        this.n = va1Var;
    }

    @Override // b4
    public final String i() {
        ta1 ta1Var = (ta1) this.n.a.get();
        if (ta1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ta1Var.a + "]";
    }
}
