// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum e6c extends c7c {
    public e6c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        int[] c = m4cVar.c(null, false);
        if (c == null) {
            m4cVar.f('&');
        } else {
            m4cVar.h(new String(c, 0, c.length));
        }
        m4cVar.c = c7c.c;
    }
}
