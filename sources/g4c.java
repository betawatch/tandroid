// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum g4c extends m4c {
    public g4c() {
        super("BogusDoctype", 65);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        h2c h2cVar = m4c.a;
        if (d == '>') {
            w1cVar.j();
            w1cVar.c = h2cVar;
        } else {
            if (d != 65535) {
                return;
            }
            w1cVar.j();
            w1cVar.c = h2cVar;
        }
    }
}
