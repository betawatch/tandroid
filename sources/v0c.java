// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum v0c extends p2c {
    public v0c() {
        super("CharacterReferenceInData", 1);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        int[] c = zzbVar.c(null, false);
        if (c == null) {
            zzbVar.f('&');
        } else {
            zzbVar.h(new String(c, 0, c.length));
        }
        zzbVar.c = p2c.a;
    }
}
