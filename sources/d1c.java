// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum d1c extends x1c {
    public d1c() {
        super("DoctypeName", 52);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        if (wk1Var.o()) {
            yybVar.e.append(wk1Var.e());
            return;
        }
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            yybVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            szb szbVar = x1c.a;
            if (d == '>') {
                hzbVar.j();
                hzbVar.c = szbVar;
                return;
            } else if (d == 65535) {
                hzbVar.l(this);
                hzbVar.j();
                hzbVar.c = szbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                yybVar.e.append(d);
                return;
            }
        }
        hzbVar.c = x1c.r0;
    }
}
