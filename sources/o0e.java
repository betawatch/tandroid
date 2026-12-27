// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum o0e extends u0e {
    public o0e() {
        super("BogusDoctype", 65);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        pyd pydVar = u0e.a;
        if (d == '>') {
            eydVar.j();
            eydVar.c = pydVar;
        } else {
            if (d != 65535) {
                return;
            }
            eydVar.j();
            eydVar.c = pydVar;
        }
    }
}
