// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sc1 extends b4 {
    public final /* synthetic */ tc1 n;

    public sc1(tc1 tc1Var) {
        this.n = tc1Var;
    }

    @Override // b4
    public final String i() {
        rc1 rc1Var = (rc1) this.n.a.get();
        if (rc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + rc1Var.a + "]";
    }
}
