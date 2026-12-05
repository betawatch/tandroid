// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum h3c extends f4c {
    public h3c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        int[] c = p1cVar.c(null, false);
        if (c == null) {
            p1cVar.f('&');
        } else {
            p1cVar.h(new String(c, 0, c.length));
        }
        p1cVar.c = f4c.c;
    }
}
