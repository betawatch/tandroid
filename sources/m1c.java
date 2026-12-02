// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
