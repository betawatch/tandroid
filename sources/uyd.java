// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum uyd extends u0e {
    public uyd() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.j()) {
            eydVar.l(this);
            eydVar.c = u0e.a;
            return;
        }
        char d = in1Var.d();
        syd sydVar = u0e.O;
        if (d == 0) {
            eydVar.m(this);
            eydVar.f((char) 65533);
            eydVar.c = sydVar;
        } else {
            if (d == '-') {
                eydVar.f(d);
                return;
            }
            if (d == '<') {
                eydVar.c = u0e.R;
            } else if (d != '>') {
                eydVar.f(d);
                eydVar.c = sydVar;
            } else {
                eydVar.f(d);
                eydVar.c = u0e.f;
            }
        }
    }
}
