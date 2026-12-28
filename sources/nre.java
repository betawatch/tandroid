// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum nre extends vre {
    public nre() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            woeVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            fpeVar.c = vre.F0;
            return;
        }
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.m(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        } else {
            if (d != 65535) {
                woeVar.g.append(d);
                return;
            }
            fpeVar.l(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        }
    }
}
