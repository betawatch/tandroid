// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum tgc extends rhc {
    public tgc() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        int[] c = bfcVar.c(null, false);
        if (c == null) {
            bfcVar.f('&');
        } else {
            bfcVar.h(new String(c, 0, c.length));
        }
        bfcVar.c = rhc.c;
    }
}
