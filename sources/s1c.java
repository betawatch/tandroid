// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum s1c extends q2c {
    public s1c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        int[] c = a0cVar.c(null, false);
        if (c == null) {
            a0cVar.f('&');
        } else {
            a0cVar.h(new String(c, 0, c.length));
        }
        a0cVar.c = q2c.c;
    }
}
