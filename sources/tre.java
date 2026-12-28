// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum tre extends vre {
    public tre() {
        super("TagOpen", 7);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char i = xl1Var.i();
        if (i == '!') {
            fpeVar.a(vre.k0);
            return;
        }
        if (i == '/') {
            fpeVar.a(vre.n);
            return;
        }
        if (i == '?') {
            fpeVar.a(vre.j0);
            return;
        }
        if (xl1Var.o()) {
            fpeVar.d(true);
            fpeVar.c = vre.r;
        } else {
            fpeVar.m(this);
            fpeVar.f('<');
            fpeVar.c = vre.a;
        }
    }
}
