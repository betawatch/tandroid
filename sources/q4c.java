// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum q4c extends g5c {
    public q4c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        h2c h2cVar = q2cVar.m;
        char d = ul1Var.d();
        if (d == 0) {
            q2cVar.m(this);
            h2cVar.f.append((char) 65533);
            return;
        }
        if (d == '\"') {
            q2cVar.c = g5c.w0;
            return;
        }
        b3c b3cVar = g5c.a;
        if (d == '>') {
            q2cVar.m(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        } else {
            if (d != 65535) {
                h2cVar.f.append(d);
                return;
            }
            q2cVar.l(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        }
    }
}
