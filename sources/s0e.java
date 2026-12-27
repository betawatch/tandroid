// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum s0e extends u0e {
    public s0e() {
        super("TagOpen", 7);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        char i = in1Var.i();
        if (i == '!') {
            eydVar.a(u0e.k0);
            return;
        }
        if (i == '/') {
            eydVar.a(u0e.n);
            return;
        }
        if (i == '?') {
            eydVar.a(u0e.j0);
            return;
        }
        if (in1Var.o()) {
            eydVar.d(true);
            eydVar.c = u0e.r;
        } else {
            eydVar.m(this);
            eydVar.f('<');
            eydVar.c = u0e.a;
        }
    }
}
