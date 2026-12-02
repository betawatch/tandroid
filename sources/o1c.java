// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum o1c extends x1c {
    public o1c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        yyb yybVar = hzbVar.m;
        char d = wk1Var.d();
        if (d == 0) {
            hzbVar.m(this);
            yybVar.g.append((char) 65533);
            return;
        }
        if (d == '\"') {
            hzbVar.c = x1c.C0;
            return;
        }
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.m(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        } else {
            if (d != 65535) {
                yybVar.g.append(d);
                return;
            }
            hzbVar.l(this);
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
