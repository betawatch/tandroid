// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum i6c extends e7c {
    public i6c() {
        super("Doctype", 50);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        j6c j6cVar = e7c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            o4cVar.c = j6cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                o4cVar.m(this);
                o4cVar.c = j6cVar;
                return;
            }
            o4cVar.l(this);
        }
        o4cVar.m(this);
        o4cVar.m.s();
        o4cVar.j();
        o4cVar.c = e7c.a;
    }
}
