// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum m6c extends e7c {
    public m6c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            o4cVar.c = e7c.t0;
            return;
        }
        if (d == '\"') {
            o4cVar.m(this);
            o4cVar.c = e7c.u0;
            return;
        }
        if (d == '\'') {
            o4cVar.m(this);
            o4cVar.c = e7c.v0;
            return;
        }
        z4c z4cVar = e7c.a;
        if (d == '>') {
            o4cVar.m(this);
            o4cVar.j();
            o4cVar.c = z4cVar;
        } else if (d != 65535) {
            o4cVar.m(this);
            o4cVar.c = e7c.D0;
        } else {
            o4cVar.l(this);
            o4cVar.j();
            o4cVar.c = z4cVar;
        }
    }
}
