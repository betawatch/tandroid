// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum c3f extends w3f {
    public c3f() {
        super("DoctypeName", 52);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        x0f x0fVar = g1fVar.m;
        if (yk1Var.o()) {
            x0fVar.e.append(yk1Var.e());
            return;
        }
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.m(this);
            x0fVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            r1f r1fVar = w3f.a;
            if (d == '>') {
                g1fVar.j();
                g1fVar.c = r1fVar;
                return;
            } else if (d == 65535) {
                g1fVar.l(this);
                g1fVar.j();
                g1fVar.c = r1fVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                x0fVar.e.append(d);
                return;
            }
        }
        g1fVar.c = w3f.u0;
    }
}
