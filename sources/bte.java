// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum bte extends wue {
    public bte() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char i = yl1Var.i();
        if (i == 0) {
            gseVar.m(this);
            yl1Var.a();
            gseVar.f((char) 65533);
        } else if (i == '-') {
            gseVar.f(i);
            gseVar.a(wue.W);
        } else if (i == '<') {
            gseVar.f(i);
            gseVar.a(wue.Y);
        } else if (i != 65535) {
            gseVar.h(yl1Var.g('-', '<', 0));
        } else {
            gseVar.l(this);
            gseVar.c = wue.a;
        }
    }
}
