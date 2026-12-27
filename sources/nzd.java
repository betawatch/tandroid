// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum nzd extends u0e {
    public nzd() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        fzd fzdVar = u0e.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            eydVar.c = fzdVar;
            return;
        }
        if (d == '/') {
            eydVar.c = u0e.i0;
            return;
        }
        pyd pydVar = u0e.a;
        if (d == '>') {
            eydVar.k();
            eydVar.c = pydVar;
        } else if (d == 65535) {
            eydVar.l(this);
            eydVar.c = pydVar;
        } else {
            eydVar.m(this);
            in1Var.q();
            eydVar.c = fzdVar;
        }
    }
}
