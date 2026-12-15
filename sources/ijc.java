// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ijc implements b03, c03 {
    public static final ijc a = new ijc();

    @Override // d03
    public final Object fold(Object obj, jw4 jw4Var) {
        return jw4Var.invoke(obj, this);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return bpe.a(this, c03Var);
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        return bpe.b(this, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return bpe.c(this, d03Var);
    }

    @Override // b03
    public final c03 getKey() {
        return this;
    }
}
