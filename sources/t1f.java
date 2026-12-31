// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum t1f extends s3f {
    public t1f() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            c1fVar.e();
            c1fVar.h.append(fl1Var.i());
            c1fVar.h("<" + fl1Var.i());
            c1fVar.a(s3f.U);
            return;
        }
        if (fl1Var.m('/')) {
            c1fVar.e();
            c1fVar.a(s3f.S);
        } else {
            c1fVar.f('<');
            c1fVar.c = s3f.O;
        }
    }
}
