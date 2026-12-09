// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum h4c extends g5c {
    public h4c() {
        super("CommentEnd", 48);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        g2c g2cVar = q2cVar.n;
        char d = ul1Var.d();
        f4c f4cVar = g5c.k0;
        if (d == 0) {
            q2cVar.m(this);
            StringBuilder sb = g2cVar.e;
            sb.append("--");
            sb.append((char) 65533);
            q2cVar.c = f4cVar;
            return;
        }
        if (d == '!') {
            q2cVar.m(this);
            q2cVar.c = g5c.n0;
            return;
        }
        if (d == '-') {
            q2cVar.m(this);
            g2cVar.e.append('-');
            return;
        }
        b3c b3cVar = g5c.a;
        if (d == '>') {
            q2cVar.i();
            q2cVar.c = b3cVar;
        } else if (d == 65535) {
            q2cVar.l(this);
            q2cVar.i();
            q2cVar.c = b3cVar;
        } else {
            q2cVar.m(this);
            StringBuilder sb2 = g2cVar.e;
            sb2.append("--");
            sb2.append(d);
            q2cVar.c = f4cVar;
        }
    }
}
