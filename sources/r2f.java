// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum r2f extends s3f {
    public r2f() {
        super("Comment", 46);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        s0f s0fVar = c1fVar.n;
        char i = fl1Var.i();
        if (i == 0) {
            c1fVar.m(this);
            fl1Var.a();
            s0fVar.e.append((char) 65533);
        } else if (i == '-') {
            c1fVar.a(s3f.o0);
        } else {
            if (i != 65535) {
                s0fVar.e.append(fl1Var.g('-', 0));
                return;
            }
            c1fVar.l(this);
            c1fVar.i();
            c1fVar.c = s3f.a;
        }
    }
}
