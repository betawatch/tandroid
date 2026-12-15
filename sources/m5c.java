// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum m5c extends a7c {
    public m5c() {
        super("AttributeName", 34);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        String h = ul1Var.h(a7c.H0);
        e4c e4cVar = k4cVar.i;
        String str = e4cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        e4cVar.g = h;
        char d = ul1Var.d();
        if (d == 0) {
            k4cVar.m(this);
            k4cVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    k4cVar.c = a7c.f0;
                    return;
                }
                v4c v4cVar = a7c.a;
                if (d == 65535) {
                    k4cVar.l(this);
                    k4cVar.c = v4cVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case rv7.w0 /* 60 */:
                            break;
                        case rv7.x0 /* 61 */:
                            k4cVar.c = a7c.a0;
                            break;
                        case rv7.y0 /* 62 */:
                            k4cVar.k();
                            k4cVar.c = v4cVar;
                            break;
                        default:
                            k4cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            k4cVar.m(this);
            k4cVar.i.u(d);
            return;
        }
        k4cVar.c = a7c.Z;
    }
}
