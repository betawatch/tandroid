// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum h1c extends x1c {
    public h1c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            yybVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            hzbVar.c = x1c.w0;
            return;
        }
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.m(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        } else {
            if (d != 65535) {
                yybVar.f.append(d);
                return;
            }
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
