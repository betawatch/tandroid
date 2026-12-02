// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum i2c extends q2c {
    public i2c() {
        super("DoctypeSystemIdentifier_singleQuoted", 63);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        char d = jl1Var.d();
        if (d == 0) {
            a0cVar.m(this);
            rzbVar.g.append((char) 65533);
            return;
        }
        if (d == '\'') {
            a0cVar.c = q2c.C0;
            return;
        }
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.m(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else {
            if (d != 65535) {
                rzbVar.g.append(d);
                return;
            }
            a0cVar.l(this);
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
