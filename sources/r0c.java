// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum r0c extends p2c {
    public r0c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (!jl1Var.o()) {
            zzbVar.h("</");
            zzbVar.c = p2c.L;
            return;
        }
        zzbVar.d(false);
        uzb uzbVar = zzbVar.i;
        char i = jl1Var.i();
        uzbVar.getClass();
        uzbVar.y(String.valueOf(i));
        zzbVar.h.append(jl1Var.i());
        zzbVar.a(p2c.Q);
    }
}
