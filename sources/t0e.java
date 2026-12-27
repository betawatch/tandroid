// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum t0e extends u0e {
    public t0e() {
        super("EndTagOpen", 8);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        boolean j = in1Var.j();
        pyd pydVar = u0e.a;
        if (j) {
            eydVar.l(this);
            eydVar.h("</");
            eydVar.c = pydVar;
        } else if (in1Var.o()) {
            eydVar.d(false);
            eydVar.c = u0e.r;
        } else if (in1Var.m('>')) {
            eydVar.m(this);
            eydVar.a(pydVar);
        } else {
            eydVar.m(this);
            eydVar.a(u0e.j0);
        }
    }
}
