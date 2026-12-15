// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum q5c extends e7c {
    public q5c() {
        super("AttributeName", 34);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        String h = ul1Var.h(e7c.H0);
        i4c i4cVar = o4cVar.i;
        String str = i4cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        i4cVar.g = h;
        char d = ul1Var.d();
        if (d == 0) {
            o4cVar.m(this);
            o4cVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            o4cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            o4cVar.m(this);
            o4cVar.i.u(d);
            return;
        }
        o4cVar.c = e7c.Z;
    }
}
