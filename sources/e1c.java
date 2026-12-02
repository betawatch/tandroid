// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum e1c extends x1c {
    public e1c() {
        super("AfterDoctypeName", 53);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        szb szbVar = x1c.a;
        if (j) {
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
            return;
        }
        if (wk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            wk1Var.a();
            return;
        }
        if (wk1Var.m('>')) {
            hzbVar.j();
            hzbVar.a(szbVar);
        } else if (wk1Var.l("PUBLIC")) {
            hzbVar.c = x1c.s0;
        } else if (wk1Var.l("SYSTEM")) {
            hzbVar.c = x1c.y0;
        } else {
            hzbVar.m(this);
            hzbVar.a(x1c.D0);
        }
    }
}
