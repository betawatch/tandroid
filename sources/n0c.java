// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum n0c extends q2c {
    public n0c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (!jl1Var.m('-')) {
            a0cVar.c = q2c.f;
        } else {
            a0cVar.f('-');
            a0cVar.a(q2c.N);
        }
    }
}
