// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum e0e extends u0e {
    public e0e() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        vxd vxdVar = eydVar.m;
        char d = in1Var.d();
        if (d == 0) {
            eydVar.m(this);
            vxdVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            eydVar.c = u0e.z0;
            return;
        }
        pyd pydVar = u0e.a;
        if (d == '>') {
            eydVar.m(this);
            eydVar.j();
            eydVar.c = pydVar;
        } else {
            if (d != 65535) {
                vxdVar.f.append(d);
                return;
            }
            eydVar.l(this);
            eydVar.j();
            eydVar.c = pydVar;
        }
    }
}
