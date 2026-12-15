// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
