// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rc1 extends b4 {
    public final /* synthetic */ sc1 n;

    public rc1(sc1 sc1Var) {
        this.n = sc1Var;
    }

    @Override // b4
    public final String i() {
        qc1 qc1Var = (qc1) this.n.a.get();
        if (qc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + qc1Var.a + "]";
    }
}
