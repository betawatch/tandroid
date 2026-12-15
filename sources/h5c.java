// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public enum h5c extends t6c {
    public h5c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // t6c
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l5c l5cVar = t6c.d0;
        if (d == 0) {
            d4cVar.m(this);
            d4cVar.i.v((char) 65533);
            d4cVar.c = l5cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                d4cVar.c = t6c.b0;
                return;
            }
            if (d != '`') {
                o4c o4cVar = t6c.a;
                if (d == 65535) {
                    d4cVar.l(this);
                    d4cVar.k();
                    d4cVar.c = o4cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    ul1Var.q();
                    d4cVar.c = l5cVar;
                    return;
                }
                if (d == '\'') {
                    d4cVar.c = t6c.c0;
                    return;
                }
                switch (d) {
                    case ov7.w0 /* 60 */:
                    case ov7.x0 /* 61 */:
                        break;
                    case ov7.y0 /* 62 */:
                        d4cVar.m(this);
                        d4cVar.k();
                        d4cVar.c = o4cVar;
                        break;
                    default:
                        ul1Var.q();
                        d4cVar.c = l5cVar;
                        break;
                }
                return;
            }
            d4cVar.m(this);
            d4cVar.i.v(d);
            d4cVar.c = l5cVar;
        }
    }
}
