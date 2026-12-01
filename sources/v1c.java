// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
