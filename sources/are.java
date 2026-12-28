// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum are extends vre {
    public are() {
        super("BeforeDoctypeName", 51);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        woe woeVar = fpeVar.m;
        boolean o = xl1Var.o();
        bre breVar = vre.t0;
        if (o) {
            woeVar.s();
            fpeVar.c = breVar;
            return;
        }
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            woeVar.s();
            woeVar.e.append((char) 65533);
            fpeVar.c = breVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                fpeVar.l(this);
                woeVar.s();
                fpeVar.j();
                fpeVar.c = vre.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            woeVar.s();
            woeVar.e.append(d);
            fpeVar.c = breVar;
        }
    }
}
