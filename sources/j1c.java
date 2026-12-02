// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum j1c extends x1c {
    public j1c() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            hzbVar.c = x1c.x0;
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
            hzbVar.j();
            hzbVar.c = szbVar;
        } else if (d != 65535) {
            hzbVar.m(this);
            hzbVar.c = x1c.D0;
        } else {
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
