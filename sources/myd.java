// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum myd extends u0e {
    public myd() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        if (d == '!') {
            eydVar.h("<!");
            eydVar.c = u0e.M;
        } else if (d == '/') {
            eydVar.e();
            eydVar.c = u0e.K;
        } else {
            eydVar.h("<");
            in1Var.q();
            eydVar.c = u0e.f;
        }
    }
}
