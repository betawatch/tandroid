// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum r1c extends x1c {
    public r1c() {
        super("BogusDoctype", 65);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.j();
            hzbVar.c = szbVar;
        } else {
            if (d != 65535) {
                return;
            }
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
