// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum upe extends vre {
    public upe() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.j()) {
            fpeVar.l(this);
            fpeVar.c = vre.a;
            return;
        }
        char d = xl1Var.d();
        tpe tpeVar = vre.O;
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.f((char) 65533);
            fpeVar.c = tpeVar;
        } else if (d == '-') {
            fpeVar.f(d);
            fpeVar.c = vre.Q;
        } else if (d == '<') {
            fpeVar.c = vre.R;
        } else {
            fpeVar.f(d);
            fpeVar.c = tpeVar;
        }
    }
}
