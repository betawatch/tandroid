// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum pzb extends x1c {
    public pzb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        if (d == '!') {
            hzbVar.h("<!");
            hzbVar.c = x1c.J;
        } else if (d == '/') {
            hzbVar.e();
            hzbVar.c = x1c.H;
        } else {
            hzbVar.h("<");
            wk1Var.q();
            hzbVar.c = x1c.f;
        }
    }
}
