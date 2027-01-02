// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum c2f extends w3f {
    public c2f() {
        super("CharacterReferenceInData", 1);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        int[] c = g1fVar.c(null, false);
        if (c == null) {
            g1fVar.f('&');
        } else {
            g1fVar.h(new String(c, 0, c.length));
        }
        g1fVar.c = w3f.a;
    }
}
