// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum o2c extends m4c {
    public o2c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (!pl1Var.o()) {
            w1cVar.h("</");
            w1cVar.c = m4c.L;
            return;
        }
        w1cVar.d(false);
        r1c r1cVar = w1cVar.i;
        char i = pl1Var.i();
        r1cVar.getClass();
        r1cVar.y(String.valueOf(i));
        w1cVar.h.append(pl1Var.i());
        w1cVar.a(m4c.Q);
    }
}
