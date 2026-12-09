// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum s3c extends g5c {
    public s3c() {
        super("AttributeName", 34);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String h = ul1Var.h(g5c.H0);
        l2c l2cVar = q2cVar.i;
        String str = l2cVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        l2cVar.g = h;
        char d = ul1Var.d();
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            q2cVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            q2cVar.m(this);
            q2cVar.i.u(d);
            return;
        }
        q2cVar.c = g5c.Z;
    }
}
