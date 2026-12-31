// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum u1f extends s3f {
    public u1f() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (!fl1Var.o()) {
            c1fVar.h("</");
            c1fVar.c = s3f.O;
            return;
        }
        c1fVar.d(false);
        x0f x0fVar = c1fVar.i;
        char i = fl1Var.i();
        x0fVar.getClass();
        x0fVar.y(String.valueOf(i));
        c1fVar.h.append(fl1Var.i());
        c1fVar.a(s3f.T);
    }
}
