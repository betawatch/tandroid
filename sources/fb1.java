// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fb1 extends b4 {
    public final /* synthetic */ gb1 n;

    public fb1(gb1 gb1Var) {
        this.n = gb1Var;
    }

    @Override // b4
    public final String i() {
        eb1 eb1Var = (eb1) this.n.a.get();
        if (eb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + eb1Var.a + "]";
    }
}
