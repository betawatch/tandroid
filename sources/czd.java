// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum czd extends u0e {
    public czd() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        zyd zydVar = u0e.V;
        if (d == 0) {
            eydVar.m(this);
            eydVar.f((char) 65533);
            eydVar.c = zydVar;
            return;
        }
        if (d == '-') {
            eydVar.f(d);
            return;
        }
        if (d == '<') {
            eydVar.f(d);
            eydVar.c = u0e.Y;
        } else if (d == '>') {
            eydVar.f(d);
            eydVar.c = u0e.f;
        } else if (d != 65535) {
            eydVar.f(d);
            eydVar.c = zydVar;
        } else {
            eydVar.l(this);
            eydVar.c = u0e.a;
        }
    }
}
