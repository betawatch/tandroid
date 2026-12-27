// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum syd extends u0e {
    public syd() {
        super("ScriptDataEscaped", 21);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.j()) {
            eydVar.l(this);
            eydVar.c = u0e.a;
            return;
        }
        char i = in1Var.i();
        if (i == 0) {
            eydVar.m(this);
            in1Var.a();
            eydVar.f((char) 65533);
        } else if (i == '-') {
            eydVar.f('-');
            eydVar.a(u0e.P);
        } else if (i != '<') {
            eydVar.h(in1Var.g('-', '<', 0));
        } else {
            eydVar.a(u0e.R);
        }
    }
}
