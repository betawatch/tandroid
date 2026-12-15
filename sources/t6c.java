// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum t6c extends e7c {
    public t6c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            o4cVar.c = e7c.z0;
            return;
        }
        if (d == '\"') {
            o4cVar.m(this);
            o4cVar.c = e7c.A0;
            return;
        }
        if (d == '\'') {
            o4cVar.m(this);
            o4cVar.c = e7c.B0;
            return;
        }
        z4c z4cVar = e7c.a;
        if (d == '>') {
            o4cVar.m(this);
            o4cVar.j();
            o4cVar.c = z4cVar;
        } else if (d != 65535) {
            o4cVar.m(this);
            o4cVar.j();
        } else {
            o4cVar.l(this);
            o4cVar.j();
            o4cVar.c = z4cVar;
        }
    }
}
