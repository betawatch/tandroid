// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum i1f extends s3f {
    public i1f() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            c1fVar.d(false);
            c1fVar.c = s3f.I;
        } else {
            c1fVar.h("</");
            c1fVar.c = s3f.e;
        }
    }
}
