// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum npe extends vre {
    public npe() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        if (d == '!') {
            fpeVar.h("<!");
            fpeVar.c = vre.M;
        } else if (d == '/') {
            fpeVar.e();
            fpeVar.c = vre.K;
        } else {
            fpeVar.h("<");
            xl1Var.q();
            fpeVar.c = vre.f;
        }
    }
}
