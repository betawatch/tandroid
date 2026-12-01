// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
