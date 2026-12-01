// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum a1c extends v1c {
    public a1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        boolean o = wk1Var.o();
        b1c b1cVar = v1c.q0;
        if (o) {
            wybVar.s();
            fzbVar.c = b1cVar;
            return;
        }
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.m(this);
            wybVar.s();
            wybVar.e.append((char) 65533);
            fzbVar.c = b1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                fzbVar.l(this);
                wybVar.s();
                fzbVar.j();
                fzbVar.c = v1c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            wybVar.s();
            wybVar.e.append(d);
            fzbVar.c = b1cVar;
        }
    }
}
