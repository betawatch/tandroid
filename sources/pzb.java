// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
