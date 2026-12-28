// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum pre extends vre {
    public pre() {
        super("BogusDoctype", 65);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.j();
            fpeVar.c = qpeVar;
        } else {
            if (d != 65535) {
                return;
            }
            fpeVar.j();
            fpeVar.c = qpeVar;
        }
    }
}
