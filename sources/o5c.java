// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum o5c extends a7c {
    public o5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        s5c s5cVar = a7c.d0;
        if (d == 0) {
            k4cVar.m(this);
            k4cVar.i.v((char) 65533);
            k4cVar.c = s5cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                k4cVar.c = a7c.b0;
                return;
            }
            if (d != '`') {
                v4c v4cVar = a7c.a;
                if (d == 65535) {
                    k4cVar.l(this);
                    k4cVar.k();
                    k4cVar.c = v4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    ul1Var.q();
                    k4cVar.c = s5cVar;
                    return;
                }
                if (d == '\'') {
                    k4cVar.c = a7c.c0;
                    return;
                }
                switch (d) {
                    case rv7.w0 /* 60 */:
                    case rv7.x0 /* 61 */:
                        break;
                    case rv7.y0 /* 62 */:
                        k4cVar.m(this);
                        k4cVar.k();
                        k4cVar.c = v4cVar;
                        break;
                    default:
                        ul1Var.q();
                        k4cVar.c = s5cVar;
                        break;
                }
                return;
            }
            k4cVar.m(this);
            k4cVar.i.v(d);
            k4cVar.c = s5cVar;
        }
    }
}
