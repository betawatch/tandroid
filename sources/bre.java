// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum bre extends vre {
    public bre() {
        super("DoctypeName", 52);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        if (xl1Var.o()) {
            woeVar.e.append(xl1Var.e());
            return;
        }
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            woeVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            qpe qpeVar = vre.a;
            if (d == '>') {
                fpeVar.j();
                fpeVar.c = qpeVar;
                return;
            } else if (d == 65535) {
                fpeVar.l(this);
                fpeVar.j();
                fpeVar.c = qpeVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                woeVar.e.append(d);
                return;
            }
        }
        fpeVar.c = vre.u0;
    }
}
