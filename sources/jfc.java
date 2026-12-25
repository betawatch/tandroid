// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum jfc extends hgc {
    public jfc() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        int[] c = rdcVar.c(null, false);
        if (c == null) {
            rdcVar.f('&');
        } else {
            rdcVar.h(new String(c, 0, c.length));
        }
        rdcVar.c = hgc.c;
    }
}
