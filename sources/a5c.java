// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum a5c extends g5c {
    public a5c() {
        super("BogusDoctype", 65);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        b3c b3cVar = g5c.a;
        if (d == '>') {
            q2cVar.j();
            q2cVar.c = b3cVar;
        } else {
            if (d != 65535) {
                return;
            }
            q2cVar.j();
            q2cVar.c = b3cVar;
        }
    }
}
