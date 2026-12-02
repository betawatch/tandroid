// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum p1c extends x1c {
    public p1c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            yybVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            hzbVar.c = x1c.C0;
            return;
        }
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.m(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        } else {
            if (d != 65535) {
                yybVar.g.append(d);
                return;
            }
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
