// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum n0c extends p2c {
    public n0c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            zzbVar.l(this);
            zzbVar.c = p2c.a;
            return;
        }
        char i = jl1Var.i();
        if (i == 0) {
            zzbVar.m(this);
            jl1Var.a();
            zzbVar.f((char) 65533);
        } else if (i == '-') {
            zzbVar.f('-');
            zzbVar.a(p2c.M);
        } else if (i != '<') {
            zzbVar.h(jl1Var.g('-', '<', 0));
        } else {
            zzbVar.a(p2c.O);
        }
    }
}
