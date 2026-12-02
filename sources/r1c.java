// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public enum r1c extends x1c {
    public r1c() {
        super("BogusDoctype", 65);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        char d = wk1Var.d();
        szb szbVar = x1c.a;
        if (d == '>') {
            hzbVar.j();
            hzbVar.c = szbVar;
        } else {
            if (d != 65535) {
                return;
            }
            hzbVar.j();
            hzbVar.c = szbVar;
        }
    }
}
