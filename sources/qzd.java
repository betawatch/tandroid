// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum qzd extends u0e {
    public qzd() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.k("--")) {
            eydVar.n.s();
            eydVar.c = u0e.l0;
        } else if (in1Var.l("DOCTYPE")) {
            eydVar.c = u0e.r0;
        } else if (in1Var.k("[CDATA[")) {
            eydVar.e();
            eydVar.c = u0e.H0;
        } else {
            eydVar.m(this);
            eydVar.a(u0e.j0);
        }
    }
}
