// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum b1c extends v1c {
    public b1c() {
        super("DoctypeName", 52);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        wyb wybVar = fzbVar.m;
        if (wk1Var.o()) {
            wybVar.e.append(wk1Var.e());
            return;
        }
        char d = wk1Var.d();
        if (d == 0) {
            fzbVar.m(this);
            wybVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            qzb qzbVar = v1c.a;
            if (d == '>') {
                fzbVar.j();
                fzbVar.c = qzbVar;
                return;
            } else if (d == 65535) {
                fzbVar.l(this);
                fzbVar.j();
                fzbVar.c = qzbVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                wybVar.e.append(d);
                return;
            }
        }
        fzbVar.c = v1c.r0;
    }
}
