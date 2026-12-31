// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum t2f extends s3f {
    public t2f() {
        super("CommentEnd", 48);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        s0f s0fVar = c1fVar.n;
        char d = fl1Var.d();
        r2f r2fVar = s3f.n0;
        if (d == 0) {
            c1fVar.m(this);
            StringBuilder sb = s0fVar.e;
            sb.append("--");
            sb.append((char) 65533);
            c1fVar.c = r2fVar;
            return;
        }
        if (d == '!') {
            c1fVar.m(this);
            c1fVar.c = s3f.q0;
            return;
        }
        if (d == '-') {
            c1fVar.m(this);
            s0fVar.e.append('-');
            return;
        }
        n1f n1fVar = s3f.a;
        if (d == '>') {
            c1fVar.i();
            c1fVar.c = n1fVar;
        } else if (d == 65535) {
            c1fVar.l(this);
            c1fVar.i();
            c1fVar.c = n1fVar;
        } else {
            c1fVar.m(this);
            StringBuilder sb2 = s0fVar.e;
            sb2.append("--");
            sb2.append(d);
            c1fVar.c = r2fVar;
        }
    }
}
