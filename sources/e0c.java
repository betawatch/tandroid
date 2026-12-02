// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum e0c extends x1c {
    public e0c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        c0c c0cVar = x1c.S;
        if (d == 0) {
            hzbVar.m(this);
            hzbVar.f((char) 65533);
            hzbVar.c = c0cVar;
        } else if (d == '-') {
            hzbVar.f(d);
            hzbVar.c = x1c.U;
        } else if (d == '<') {
            hzbVar.f(d);
            hzbVar.c = x1c.V;
        } else if (d != 65535) {
            hzbVar.f(d);
            hzbVar.c = c0cVar;
        } else {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
        }
    }
}
