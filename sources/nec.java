// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum nec extends lfc {
    public nec() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        int[] c = vccVar.c(null, false);
        if (c == null) {
            vccVar.f('&');
        } else {
            vccVar.h(new String(c, 0, c.length));
        }
        vccVar.c = lfc.c;
    }
}
