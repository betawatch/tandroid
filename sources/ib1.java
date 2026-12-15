// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
