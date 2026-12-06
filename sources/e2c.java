// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum e2c extends m4c {
    public e2c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        if (d == '!') {
            w1cVar.h("<!");
            w1cVar.c = m4c.J;
        } else if (d == '/') {
            w1cVar.e();
            w1cVar.c = m4c.H;
        } else {
            w1cVar.h("<");
            pl1Var.q();
            w1cVar.c = m4c.f;
        }
    }
}
