// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum n5c extends a7c {
    public n5c() {
        super("AfterAttributeName", 35);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        m5c m5cVar = a7c.Y;
        if (d == 0) {
            k4cVar.m(this);
            k4cVar.i.u((char) 65533);
            k4cVar.c = m5cVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        k4cVar.i.A();
                        ul1Var.q();
                        k4cVar.c = m5cVar;
                        break;
                }
                return;
            }
            k4cVar.m(this);
            k4cVar.i.A();
            k4cVar.i.u(d);
            k4cVar.c = m5cVar;
        }
    }
}
