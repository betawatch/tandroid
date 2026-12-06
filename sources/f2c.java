// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum f2c extends m4c {
    public f2c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            w1cVar.d(false);
            w1cVar.c = m4c.I;
        } else {
            w1cVar.h("</");
            w1cVar.c = m4c.f;
        }
    }
}
