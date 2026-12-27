// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum kyd extends u0e {
    public kyd() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            eydVar.d(false);
            eydVar.c = u0e.I;
        } else {
            eydVar.h("</");
            eydVar.c = u0e.e;
        }
    }
}
