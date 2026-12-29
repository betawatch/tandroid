// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum ose extends wue {
    public ose() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        if (d == '!') {
            gseVar.h("<!");
            gseVar.c = wue.M;
        } else if (d == '/') {
            gseVar.e();
            gseVar.c = wue.K;
        } else {
            gseVar.h("<");
            yl1Var.q();
            gseVar.c = wue.f;
        }
    }
}
