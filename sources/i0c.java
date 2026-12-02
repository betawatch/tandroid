// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum i0c extends q2c {
    public i0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '!') {
            a0cVar.h("<!");
            a0cVar.c = q2c.J;
        } else if (d == '/') {
            a0cVar.e();
            a0cVar.c = q2c.H;
        } else {
            a0cVar.h("<");
            jl1Var.q();
            a0cVar.c = q2c.f;
        }
    }
}
