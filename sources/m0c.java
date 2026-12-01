// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum m0c extends v1c {
    public m0c() {
        super("Rcdata", 2);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i == 0) {
            fzbVar.m(this);
            wk1Var.a();
            fzbVar.f((char) 65533);
        } else {
            if (i == '&') {
                fzbVar.a(v1c.d);
                return;
            }
            if (i == '<') {
                fzbVar.a(v1c.s);
            } else if (i != 65535) {
                fzbVar.h(wk1Var.g('&', '<', 0));
            } else {
                fzbVar.g(new xyb());
            }
        }
    }
}
