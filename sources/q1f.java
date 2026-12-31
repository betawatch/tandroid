// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum q1f extends s3f {
    public q1f() {
        super("ScriptDataEscaped", 21);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.j()) {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
            return;
        }
        char i = fl1Var.i();
        if (i == 0) {
            c1fVar.m(this);
            fl1Var.a();
            c1fVar.f((char) 65533);
        } else if (i == '-') {
            c1fVar.f('-');
            c1fVar.a(s3f.P);
        } else if (i != '<') {
            c1fVar.h(fl1Var.g('-', '<', 0));
        } else {
            c1fVar.a(s3f.R);
        }
    }
}
