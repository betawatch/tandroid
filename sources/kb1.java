// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class kb1 extends b4 {
    public final /* synthetic */ lb1 n;

    public kb1(lb1 lb1Var) {
        this.n = lb1Var;
    }

    @Override // b4
    public final String i() {
        jb1 jb1Var = (jb1) this.n.a.get();
        if (jb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + jb1Var.a + "]";
    }
}
