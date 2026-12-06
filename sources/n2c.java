// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum n2c extends m4c {
    public n2c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            w1cVar.e();
            w1cVar.h.append(pl1Var.i());
            w1cVar.h("<" + pl1Var.i());
            w1cVar.a(m4c.R);
            return;
        }
        if (pl1Var.m('/')) {
            w1cVar.e();
            w1cVar.a(m4c.P);
        } else {
            w1cVar.f('<');
            w1cVar.c = m4c.L;
        }
    }
}
