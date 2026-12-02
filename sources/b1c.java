// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
