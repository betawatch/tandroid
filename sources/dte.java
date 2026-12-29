// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum dte extends wue {
    public dte() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        bte bteVar = wue.V;
        if (d == 0) {
            gseVar.m(this);
            gseVar.f((char) 65533);
            gseVar.c = bteVar;
        } else if (d == '-') {
            gseVar.f(d);
            gseVar.c = wue.X;
        } else if (d == '<') {
            gseVar.f(d);
            gseVar.c = wue.Y;
        } else if (d != 65535) {
            gseVar.f(d);
            gseVar.c = bteVar;
        } else {
            gseVar.l(this);
            gseVar.c = wue.a;
        }
    }
}
