// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum lzd extends u0e {
    public lzd() {
        super("Rcdata", 2);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char i = in1Var.i();
        if (i == 0) {
            eydVar.m(this);
            in1Var.a();
            eydVar.f((char) 65533);
        } else {
            if (i == '&') {
                eydVar.a(u0e.d);
                return;
            }
            if (i == '<') {
                eydVar.a(u0e.s);
            } else if (i != 65535) {
                eydVar.h(in1Var.g('&', '<', 0));
            } else {
                eydVar.g(new wxd());
            }
        }
    }
}
