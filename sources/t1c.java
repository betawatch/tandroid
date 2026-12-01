// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum t1c extends v1c {
    public t1c() {
        super("TagOpen", 7);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i == '!') {
            fzbVar.a(v1c.h0);
            return;
        }
        if (i == '/') {
            fzbVar.a(v1c.n);
            return;
        }
        if (i == '?') {
            fzbVar.a(v1c.g0);
            return;
        }
        if (wk1Var.o()) {
            fzbVar.d(true);
            fzbVar.c = v1c.r;
        } else {
            fzbVar.m(this);
            fzbVar.f('<');
            fzbVar.c = v1c.a;
        }
    }
}
