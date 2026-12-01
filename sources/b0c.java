// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum b0c extends v1c {
    public b0c() {
        super("CharacterReferenceInData", 1);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        int[] c = fzbVar.c(null, false);
        if (c == null) {
            fzbVar.f('&');
        } else {
            fzbVar.h(new String(c, 0, c.length));
        }
        fzbVar.c = v1c.a;
    }
}
