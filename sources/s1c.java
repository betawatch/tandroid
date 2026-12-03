// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public enum s1c extends q2c {
    public s1c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        int[] c = a0cVar.c(null, false);
        if (c == null) {
            a0cVar.f('&');
        } else {
            a0cVar.h(new String(c, 0, c.length));
        }
        a0cVar.c = q2c.c;
    }
}
