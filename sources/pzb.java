// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum pzb extends x1c {
    public pzb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d == '!') {
            hzbVar.h("<!");
            hzbVar.c = x1c.J;
        } else if (d == '/') {
            hzbVar.e();
            hzbVar.c = x1c.H;
        } else {
            hzbVar.h("<");
            wk1Var.q();
            hzbVar.c = x1c.f;
        }
    }
}
