// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum kyb extends izb {
    public kyb() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        int[] c = swbVar.c(null, false);
        if (c == null) {
            swbVar.f('&');
        } else {
            swbVar.h(new String(c, 0, c.length));
        }
        swbVar.c = izb.c;
    }
}
