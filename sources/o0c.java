// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum o0c extends x1c {
    public o0c() {
        super("Rcdata", 2);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i == 0) {
            hzbVar.m(this);
            wk1Var.a();
            hzbVar.f((char) 65533);
        } else {
            if (i == '&') {
                hzbVar.a(x1c.d);
                return;
            }
            if (i == '<') {
                hzbVar.a(x1c.s);
            } else if (i != 65535) {
                hzbVar.h(wk1Var.g('&', '<', 0));
            } else {
                hzbVar.g(new zyb());
            }
        }
    }
}
