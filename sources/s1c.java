// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
