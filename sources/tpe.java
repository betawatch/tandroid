// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum tpe extends vre {
    public tpe() {
        super("ScriptDataEscaped", 21);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.j()) {
            fpeVar.l(this);
            fpeVar.c = vre.a;
            return;
        }
        char i = xl1Var.i();
        if (i == 0) {
            fpeVar.m(this);
            xl1Var.a();
            fpeVar.f((char) 65533);
        } else if (i == '-') {
            fpeVar.f('-');
            fpeVar.a(vre.P);
        } else if (i != '<') {
            fpeVar.h(xl1Var.g('-', '<', 0));
        } else {
            fpeVar.a(vre.R);
        }
    }
}
