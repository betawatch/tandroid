// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum g0c extends p0c {
    public g0c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.m(this);
            qxbVar.g.append((char) 65533);
            return;
        }
        if (d == '\"') {
            zxbVar.c = p0c.C0;
            return;
        }
        kyb kybVar = p0c.a;
        if (d == '>') {
            zxbVar.m(this);
            zxbVar.j();
            zxbVar.c = kybVar;
        } else {
            if (d != 65535) {
                qxbVar.g.append(d);
                return;
            }
            zxbVar.l(this);
            zxbVar.j();
            zxbVar.c = kybVar;
        }
    }
}
