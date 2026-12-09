// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum m4c extends g5c {
    public m4c() {
        super("DoctypeName", 52);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        h2c h2cVar = q2cVar.m;
        if (ul1Var.o()) {
            h2cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d == 0) {
            q2cVar.m(this);
            h2cVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            b3c b3cVar = g5c.a;
            if (d == '>') {
                q2cVar.j();
                q2cVar.c = b3cVar;
                return;
            } else if (d == 65535) {
                q2cVar.l(this);
                q2cVar.j();
                q2cVar.c = b3cVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                h2cVar.e.append(d);
                return;
            }
        }
        q2cVar.c = g5c.r0;
    }
}
