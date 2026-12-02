// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum v1c extends x1c {
    public v1c() {
        super("TagOpen", 7);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i == '!') {
            hzbVar.a(x1c.h0);
            return;
        }
        if (i == '/') {
            hzbVar.a(x1c.n);
            return;
        }
        if (i == '?') {
            hzbVar.a(x1c.g0);
            return;
        }
        if (wk1Var.o()) {
            hzbVar.d(true);
            hzbVar.c = x1c.r;
        } else {
            hzbVar.m(this);
            hzbVar.f('<');
            hzbVar.c = x1c.a;
        }
    }
}
