// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum uqe extends vre {
    public uqe() {
        super("Comment", 46);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char i = xl1Var.i();
        if (i == 0) {
            fpeVar.m(this);
            xl1Var.a();
            voeVar.e.append((char) 65533);
        } else if (i == '-') {
            fpeVar.a(vre.o0);
        } else {
            if (i != 65535) {
                voeVar.e.append(xl1Var.g('-', 0));
                return;
            }
            fpeVar.l(this);
            fpeVar.i();
            fpeVar.c = vre.a;
        }
    }
}
