// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum u3c extends g5c {
    public u3c() {
        super("BeforeAttributeValue", 36);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        y3c y3cVar = g5c.d0;
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.i.v((char) 65533);
            q2cVar.c = y3cVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                q2cVar.c = g5c.b0;
                return;
            }
            if (d != '`') {
                b3c b3cVar = g5c.a;
                if (d == 65535) {
                    q2cVar.l(this);
                    q2cVar.k();
                    q2cVar.c = b3cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    ul1Var.q();
                    q2cVar.c = y3cVar;
                    return;
                }
                if (d == '\'') {
                    q2cVar.c = g5c.c0;
                    return;
                }
                switch (d) {
                    case dv7.w0 /* 60 */:
                    case dv7.x0 /* 61 */:
                        break;
                    case dv7.y0 /* 62 */:
                        q2cVar.m(this);
                        q2cVar.k();
                        q2cVar.c = b3cVar;
                        break;
                    default:
                        ul1Var.q();
                        q2cVar.c = y3cVar;
                        break;
                }
                return;
            }
            q2cVar.m(this);
            q2cVar.i.v(d);
            q2cVar.c = y3cVar;
        }
    }
}
