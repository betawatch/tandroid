// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum m1c extends x1c {
    public m1c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            hzbVar.c = x1c.z0;
            return;
        }
        if (d == '\"') {
            hzbVar.m(this);
            hzbVar.c = x1c.A0;
            return;
        }
        if (d == '\'') {
            hzbVar.m(this);
            hzbVar.c = x1c.B0;
            return;
        }
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.m(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        } else if (d != 65535) {
            hzbVar.m(this);
            hzbVar.j();
        } else {
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
