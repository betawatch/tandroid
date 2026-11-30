// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum uzb extends p0c {
    public uzb() {
        super("BeforeDoctypeName", 51);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        boolean o = kk1Var.o();
        vzb vzbVar = p0c.q0;
        if (o) {
            qxbVar.s();
            zxbVar.c = vzbVar;
            return;
        }
        char d = kk1Var.d();
        if (d == 0) {
            zxbVar.m(this);
            qxbVar.s();
            qxbVar.e.append((char) 65533);
            zxbVar.c = vzbVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                zxbVar.l(this);
                qxbVar.s();
                zxbVar.j();
                zxbVar.c = p0c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            qxbVar.s();
            qxbVar.e.append(d);
            zxbVar.c = vzbVar;
        }
    }
}
