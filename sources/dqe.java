// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum dqe extends vre {
    public dqe() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        aqe aqeVar = vre.V;
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.f((char) 65533);
            fpeVar.c = aqeVar;
            return;
        }
        if (d == '-') {
            fpeVar.f(d);
            return;
        }
        if (d == '<') {
            fpeVar.f(d);
            fpeVar.c = vre.Y;
        } else if (d == '>') {
            fpeVar.f(d);
            fpeVar.c = vre.f;
        } else if (d != 65535) {
            fpeVar.f(d);
            fpeVar.c = aqeVar;
        } else {
            fpeVar.l(this);
            fpeVar.c = vre.a;
        }
    }
}
