// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
