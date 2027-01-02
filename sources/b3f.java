// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum b3f extends w3f {
    public b3f() {
        super("BeforeDoctypeName", 51);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        x0f x0fVar = g1fVar.m;
        boolean o = yk1Var.o();
        c3f c3fVar = w3f.t0;
        if (o) {
            x0fVar.s();
            g1fVar.c = c3fVar;
            return;
        }
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.m(this);
            x0fVar.s();
            x0fVar.e.append((char) 65533);
            g1fVar.c = c3fVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                g1fVar.l(this);
                x0fVar.s();
                g1fVar.j();
                g1fVar.c = w3f.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            x0fVar.s();
            x0fVar.e.append(d);
            g1fVar.c = c3fVar;
        }
    }
}
