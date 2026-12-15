// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum r5c extends e7c {
    public r5c() {
        super("AfterAttributeName", 35);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        q5c q5cVar = e7c.Y;
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.i.u((char) 65533);
            o4cVar.c = q5cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    o4cVar.c = e7c.f0;
                    return;
                }
                z4c z4cVar = e7c.a;
                if (d == 65535) {
                    o4cVar.l(this);
                    o4cVar.c = z4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case uv7.w0 /* 60 */:
                        break;
                    case uv7.x0 /* 61 */:
                        o4cVar.c = e7c.a0;
                        break;
                    case uv7.y0 /* 62 */:
                        o4cVar.k();
                        o4cVar.c = z4cVar;
                        break;
                    default:
                        o4cVar.i.A();
                        ul1Var.q();
                        o4cVar.c = q5cVar;
                        break;
                }
                return;
            }
            o4cVar.m(this);
            o4cVar.i.A();
            o4cVar.i.u(d);
            o4cVar.c = q5cVar;
        }
    }
}
