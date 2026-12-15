// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum g5c extends t6c {
    public g5c() {
        super("AfterAttributeName", 35);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        f5c f5cVar = t6c.Y;
        if (d == 0) {
            d4cVar.m(this);
            d4cVar.i.u((char) 65533);
            d4cVar.c = f5cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    d4cVar.c = t6c.f0;
                    return;
                }
                o4c o4cVar = t6c.a;
                if (d == 65535) {
                    d4cVar.l(this);
                    d4cVar.c = o4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case ov7.w0 /* 60 */:
                        break;
                    case ov7.x0 /* 61 */:
                        d4cVar.c = t6c.a0;
                        break;
                    case ov7.y0 /* 62 */:
                        d4cVar.k();
                        d4cVar.c = o4cVar;
                        break;
                    default:
                        d4cVar.i.A();
                        ul1Var.q();
                        d4cVar.c = f5cVar;
                        break;
                }
                return;
            }
            d4cVar.m(this);
            d4cVar.i.A();
            d4cVar.i.u(d);
            d4cVar.c = f5cVar;
        }
    }
}
