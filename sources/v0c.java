// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum v0c extends q2c {
    public v0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            jl1Var.a();
            a0cVar.f((char) 65533);
        } else if (i == '-') {
            a0cVar.f(i);
            a0cVar.a(q2c.T);
        } else if (i == '<') {
            a0cVar.f(i);
            a0cVar.a(q2c.V);
        } else if (i != 65535) {
            a0cVar.h(jl1Var.g('-', '<', 0));
        } else {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
        }
    }
}
