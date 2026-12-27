// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum a0e extends u0e {
    public a0e() {
        super("DoctypeName", 52);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        vxd vxdVar = eydVar.m;
        if (in1Var.o()) {
            vxdVar.e.append(in1Var.e());
            return;
        }
        char d = in1Var.d();
        if (d == 0) {
            eydVar.m(this);
            vxdVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            pyd pydVar = u0e.a;
            if (d == '>') {
                eydVar.j();
                eydVar.c = pydVar;
                return;
            } else if (d == 65535) {
                eydVar.l(this);
                eydVar.j();
                eydVar.c = pydVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                vxdVar.e.append(d);
                return;
            }
        }
        eydVar.c = u0e.u0;
    }
}
