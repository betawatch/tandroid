// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum o3c extends m4c {
    public o3c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        int[] c = w1cVar.c(null, false);
        if (c == null) {
            w1cVar.f('&');
        } else {
            w1cVar.h(new String(c, 0, c.length));
        }
        w1cVar.c = m4c.c;
    }
}
