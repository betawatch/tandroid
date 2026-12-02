// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
