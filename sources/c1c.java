// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum c1c extends x1c {
    public c1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        boolean o = wk1Var.o();
        d1c d1cVar = x1c.q0;
        if (o) {
            yybVar.s();
            hzbVar.c = d1cVar;
            return;
        }
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            yybVar.s();
            yybVar.e.append((char) 65533);
            hzbVar.c = d1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                hzbVar.l(this);
                yybVar.s();
                hzbVar.j();
                hzbVar.c = x1c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            yybVar.s();
            yybVar.e.append(d);
            hzbVar.c = d1cVar;
        }
    }
}
