// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum c6c extends a7c {
    public c6c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        int[] c = k4cVar.c(null, false);
        if (c == null) {
            k4cVar.f('&');
        } else {
            k4cVar.h(new String(c, 0, c.length));
        }
        k4cVar.c = a7c.c;
    }
}
