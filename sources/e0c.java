// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public enum e0c extends q2c {
    public e0c() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(a0c a0cVar, jl1 jl1Var) {
        a0cVar.h("</".concat(a0cVar.h.toString()));
        jl1Var.q();
        a0cVar.c = q2c.c;
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            String e = jl1Var.e();
            a0cVar.i.y(e);
            a0cVar.h.append(e);
            return;
        }
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (a0cVar.n()) {
                a0cVar.c = q2c.X;
                return;
            } else {
                e(a0cVar, jl1Var);
                return;
            }
        }
        if (d == '/') {
            if (a0cVar.n()) {
                a0cVar.c = q2c.f0;
                return;
            } else {
                e(a0cVar, jl1Var);
                return;
            }
        }
        if (d != '>') {
            e(a0cVar, jl1Var);
        } else if (!a0cVar.n()) {
            e(a0cVar, jl1Var);
        } else {
            a0cVar.k();
            a0cVar.c = q2c.a;
        }
    }
}
