// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ib1 extends b4 {
    public final /* synthetic */ jb1 n;

    public ib1(jb1 jb1Var) {
        this.n = jb1Var;
    }

    @Override // b4
    public final String i() {
        hb1 hb1Var = (hb1) this.n.a.get();
        if (hb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + hb1Var.a + "]";
    }
}
