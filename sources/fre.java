// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum fre extends vre {
    public fre() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            woeVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            fpeVar.c = vre.z0;
            return;
        }
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.m(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        } else {
            if (d != 65535) {
                woeVar.f.append(d);
                return;
            }
            fpeVar.l(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        }
    }
}
