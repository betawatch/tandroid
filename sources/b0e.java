// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum b0e extends u0e {
    public b0e() {
        super("AfterDoctypeName", 53);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        boolean j = in1Var.j();
        pyd pydVar = u0e.a;
        if (j) {
            eydVar.l(this);
            eydVar.j();
            eydVar.c = pydVar;
            return;
        }
        if (in1Var.n('\t', '\n', '\r', '\f', ' ')) {
            in1Var.a();
            return;
        }
        if (in1Var.m('>')) {
            eydVar.j();
            eydVar.a(pydVar);
        } else if (in1Var.l("PUBLIC")) {
            eydVar.c = u0e.v0;
        } else if (in1Var.l("SYSTEM")) {
            eydVar.c = u0e.B0;
        } else {
            eydVar.m(this);
            eydVar.a(u0e.G0);
        }
    }
}
