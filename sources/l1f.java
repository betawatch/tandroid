// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum l1f extends s3f {
    public l1f() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            c1fVar.d(false);
            c1fVar.c = s3f.L;
        } else {
            c1fVar.h("</");
            c1fVar.c = s3f.f;
        }
    }
}
