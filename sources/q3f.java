// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum q3f extends s3f {
    public q3f() {
        super("TagOpen", 7);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char i = fl1Var.i();
        if (i == '!') {
            c1fVar.a(s3f.k0);
            return;
        }
        if (i == '/') {
            c1fVar.a(s3f.n);
            return;
        }
        if (i == '?') {
            c1fVar.a(s3f.j0);
            return;
        }
        if (fl1Var.o()) {
            c1fVar.d(true);
            c1fVar.c = s3f.r;
        } else {
            c1fVar.m(this);
            c1fVar.f('<');
            c1fVar.c = s3f.a;
        }
    }
}
