// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum r1c extends x1c {
    public r1c() {
        super("BogusDoctype", 65);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.j();
            hzbVar.c = szbVar;
        } else {
            if (d != 65535) {
                return;
            }
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
