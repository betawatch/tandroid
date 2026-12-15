// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum s5c extends e7c {
    public s5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        w5c w5cVar = e7c.d0;
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.i.v((char) 65533);
            o4cVar.c = w5cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                o4cVar.c = e7c.b0;
                return;
            }
            if (d != '`') {
                z4c z4cVar = e7c.a;
                if (d == 65535) {
                    o4cVar.l(this);
                    o4cVar.k();
                    o4cVar.c = z4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    ul1Var.q();
                    o4cVar.c = w5cVar;
                    return;
                }
                if (d == '\'') {
                    o4cVar.c = e7c.c0;
                    return;
                }
                switch (d) {
                    case uv7.w0 /* 60 */:
                    case uv7.x0 /* 61 */:
                        break;
                    case uv7.y0 /* 62 */:
                        o4cVar.m(this);
                        o4cVar.k();
                        o4cVar.c = z4cVar;
                        break;
                    default:
                        ul1Var.q();
                        o4cVar.c = w5cVar;
                        break;
                }
                return;
            }
            o4cVar.m(this);
            o4cVar.i.v(d);
            o4cVar.c = w5cVar;
        }
    }
}
