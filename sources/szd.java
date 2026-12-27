// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum szd extends u0e {
    public szd() {
        super("CommentStartDash", 45);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char d = in1Var.d();
        tzd tzdVar = u0e.n0;
        if (d == 0) {
            eydVar.m(this);
            uxdVar.e.append((char) 65533);
            eydVar.c = tzdVar;
            return;
        }
        if (d == '-') {
            eydVar.c = u0e.m0;
            return;
        }
        pyd pydVar = u0e.a;
        if (d == '>') {
            eydVar.m(this);
            eydVar.i();
            eydVar.c = pydVar;
        } else if (d != 65535) {
            uxdVar.e.append(d);
            eydVar.c = tzdVar;
        } else {
            eydVar.l(this);
            eydVar.i();
            eydVar.c = pydVar;
        }
    }
}
