// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ab1 extends b4 {
    public final /* synthetic */ bb1 n;

    public ab1(bb1 bb1Var) {
        this.n = bb1Var;
    }

    @Override // b4
    public final String i() {
        za1 za1Var = (za1) this.n.a.get();
        if (za1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + za1Var.a + "]";
    }
}
