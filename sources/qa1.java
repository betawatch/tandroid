// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qa1 extends d4 {
    public final /* synthetic */ ra1 n;

    public qa1(ra1 ra1Var) {
        this.n = ra1Var;
    }

    @Override // d4
    public final String i() {
        pa1 pa1Var = (pa1) this.n.a.get();
        if (pa1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + pa1Var.a + "]";
    }
}
