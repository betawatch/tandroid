// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum c0e extends u0e {
    public c0e() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            eydVar.c = u0e.w0;
            return;
        }
        if (d == '\"') {
            eydVar.m(this);
            eydVar.c = u0e.x0;
            return;
        }
        if (d == '\'') {
            eydVar.m(this);
            eydVar.c = u0e.y0;
            return;
        }
        pyd pydVar = u0e.a;
        if (d == '>') {
            eydVar.m(this);
            eydVar.j();
            eydVar.c = pydVar;
        } else if (d != 65535) {
            eydVar.m(this);
            eydVar.c = u0e.G0;
        } else {
            eydVar.l(this);
            eydVar.j();
            eydVar.c = pydVar;
        }
    }
}
