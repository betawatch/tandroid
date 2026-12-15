// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
