// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum tzd extends u0e {
    public tzd() {
        super("Comment", 46);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char i = in1Var.i();
        if (i == 0) {
            eydVar.m(this);
            in1Var.a();
            uxdVar.e.append((char) 65533);
        } else if (i == '-') {
            eydVar.a(u0e.o0);
        } else {
            if (i != 65535) {
                uxdVar.e.append(in1Var.g('-', 0));
                return;
            }
            eydVar.l(this);
            eydVar.i();
            eydVar.c = u0e.a;
        }
    }
}
