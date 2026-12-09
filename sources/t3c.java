// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum t3c extends g5c {
    public t3c() {
        super("AfterAttributeName", 35);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        s3c s3cVar = g5c.Y;
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.i.u((char) 65533);
            q2cVar.c = s3cVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    q2cVar.c = g5c.f0;
                    return;
                }
                b3c b3cVar = g5c.a;
                if (d == 65535) {
                    q2cVar.l(this);
                    q2cVar.c = b3cVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case dv7.w0 /* 60 */:
                        break;
                    case dv7.x0 /* 61 */:
                        q2cVar.c = g5c.a0;
                        break;
                    case dv7.y0 /* 62 */:
                        q2cVar.k();
                        q2cVar.c = b3cVar;
                        break;
                    default:
                        q2cVar.i.A();
                        ul1Var.q();
                        q2cVar.c = s3cVar;
                        break;
                }
                return;
            }
            q2cVar.m(this);
            q2cVar.i.A();
            q2cVar.i.u(d);
            q2cVar.c = s3cVar;
        }
    }
}
