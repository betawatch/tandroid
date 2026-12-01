// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum u1c extends v1c {
    public u1c() {
        super("EndTagOpen", 8);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        boolean j = wk1Var.j();
        qzb qzbVar = v1c.a;
        if (j) {
            fzbVar.l(this);
            fzbVar.h("</");
            fzbVar.c = qzbVar;
        } else if (wk1Var.o()) {
            fzbVar.d(false);
            fzbVar.c = v1c.r;
        } else if (wk1Var.m('>')) {
            fzbVar.m(this);
            fzbVar.a(qzbVar);
        } else {
            fzbVar.m(this);
            fzbVar.a(v1c.g0);
        }
    }
}
