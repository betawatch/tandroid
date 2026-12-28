// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum mqe extends vre {
    public mqe() {
        super("Rcdata", 2);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char i = xl1Var.i();
        if (i == 0) {
            fpeVar.m(this);
            xl1Var.a();
            fpeVar.f((char) 65533);
        } else {
            if (i == '&') {
                fpeVar.a(vre.d);
                return;
            }
            if (i == '<') {
                fpeVar.a(vre.s);
            } else if (i != 65535) {
                fpeVar.h(xl1Var.g('&', '<', 0));
            } else {
                fpeVar.g(new xoe());
            }
        }
    }
}
