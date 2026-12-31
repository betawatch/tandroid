// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum r1f extends s3f {
    public r1f() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.j()) {
            c1fVar.l(this);
            c1fVar.c = s3f.a;
            return;
        }
        char d = fl1Var.d();
        q1f q1fVar = s3f.O;
        if (d == 0) {
            c1fVar.m(this);
            c1fVar.f((char) 65533);
            c1fVar.c = q1fVar;
        } else if (d == '-') {
            c1fVar.f(d);
            c1fVar.c = s3f.Q;
        } else if (d == '<') {
            c1fVar.c = s3f.R;
        } else {
            c1fVar.f(d);
            c1fVar.c = q1fVar;
        }
    }
}
