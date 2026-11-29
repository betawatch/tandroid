// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum uyb extends szb {
    public uyb() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        int[] c = cxbVar.c(null, false);
        if (c == null) {
            cxbVar.f('&');
        } else {
            cxbVar.h(new String(c, 0, c.length));
        }
        cxbVar.c = szb.c;
    }
}
