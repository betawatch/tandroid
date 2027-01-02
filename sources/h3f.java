// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum h3f extends w3f {
    public h3f() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        x0f x0fVar = g1fVar.m;
        char d = yk1Var.d();
        if (d == 0) {
            g1fVar.m(this);
            x0fVar.f.append((char) 65533);
            return;
        }
        if (d == '\'') {
            g1fVar.c = w3f.z0;
            return;
        }
        r1f r1fVar = w3f.a;
        if (d == '>') {
            g1fVar.m(this);
            g1fVar.j();
            g1fVar.c = r1fVar;
        } else {
            if (d != 65535) {
                x0fVar.f.append(d);
                return;
            }
            g1fVar.l(this);
            g1fVar.j();
            g1fVar.c = r1fVar;
        }
    }
}
