// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum b1c extends x1c {
    public b1c() {
        super("Doctype", 50);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        c1c c1cVar = x1c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            hzbVar.c = c1cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                hzbVar.m(this);
                hzbVar.c = c1cVar;
                return;
            }
            hzbVar.l(this);
        }
        hzbVar.m(this);
        hzbVar.m.s();
        hzbVar.j();
        hzbVar.c = x1c.a;
    }
}
