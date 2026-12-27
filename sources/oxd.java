// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum oxd extends izd {
    public oxd() {
        super("CharacterReferenceInData", 1);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        int[] c = swdVar.c(null, false);
        if (c == null) {
            swdVar.f('&');
        } else {
            swdVar.h(new String(c, 0, c.length));
        }
        swdVar.c = izd.a;
    }
}
