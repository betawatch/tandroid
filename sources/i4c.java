// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum i4c extends g5c {
    public i4c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        int[] c = q2cVar.c(null, false);
        if (c == null) {
            q2cVar.f('&');
        } else {
            q2cVar.h(new String(c, 0, c.length));
        }
        q2cVar.c = g5c.c;
    }
}
