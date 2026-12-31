// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum u2f extends s3f {
    public u2f() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        int[] c = c1fVar.c(null, false);
        if (c == null) {
            c1fVar.f('&');
        } else {
            c1fVar.h(new String(c, 0, c.length));
        }
        c1fVar.c = s3f.c;
    }
}
