// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum d0c extends p0c {
    public d0c() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            return;
        }
        if (d == '\"') {
            zxbVar.m(this);
            zxbVar.c = p0c.A0;
            return;
        }
        if (d == '\'') {
            zxbVar.m(this);
            zxbVar.c = p0c.B0;
            return;
        }
        kyb kybVar = p0c.a;
        if (d == '>') {
            zxbVar.j();
            zxbVar.c = kybVar;
        } else if (d != 65535) {
            zxbVar.m(this);
            zxbVar.c = p0c.D0;
        } else {
            zxbVar.l(this);
            zxbVar.j();
            zxbVar.c = kybVar;
        }
    }
}
