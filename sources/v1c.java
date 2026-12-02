// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum v1c extends q2c {
    public v1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        boolean o = jl1Var.o();
        w1c w1cVar = q2c.q0;
        if (o) {
            rzbVar.s();
            a0cVar.c = w1cVar;
            return;
        }
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            rzbVar.s();
            rzbVar.e.append((char) 65533);
            a0cVar.c = w1cVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                a0cVar.l(this);
                rzbVar.s();
                a0cVar.j();
                a0cVar.c = q2c.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            rzbVar.s();
            rzbVar.e.append(d);
            a0cVar.c = w1cVar;
        }
    }
}
