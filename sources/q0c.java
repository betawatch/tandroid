// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum q0c extends x1c {
    public q0c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        i0c i0cVar = x1c.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            hzbVar.c = i0cVar;
            return;
        }
        if (d == '/') {
            hzbVar.c = x1c.f0;
            return;
        }
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.k();
            hzbVar.c = szbVar;
        } else if (d == 65535) {
            hzbVar.l(this);
            hzbVar.c = szbVar;
        } else {
            hzbVar.m(this);
            wk1Var.q();
            hzbVar.c = i0cVar;
        }
    }
}
