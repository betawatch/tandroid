// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum f0c extends x1c {
    public f0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        c0c c0cVar = x1c.S;
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.f((char) 65533);
            hzbVar.c = c0cVar;
            return;
        }
        if (d == '-') {
            hzbVar.f(d);
            return;
        }
        if (d == '<') {
            hzbVar.f(d);
            hzbVar.c = x1c.V;
        } else if (d == '>') {
            hzbVar.f(d);
            hzbVar.c = x1c.f;
        } else if (d != 65535) {
            hzbVar.f(d);
            hzbVar.c = c0cVar;
        } else {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
        }
    }
}
