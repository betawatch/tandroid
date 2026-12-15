// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum g6c extends e7c {
    public g6c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        int[] c = o4cVar.c(null, false);
        if (c == null) {
            o4cVar.f('&');
        } else {
            o4cVar.h(new String(c, 0, c.length));
        }
        o4cVar.c = e7c.c;
    }
}
