// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class su5 implements l39, w8a {
    public final Object a;

    public final Object a() {
        if (krd.b == null) {
            krd.b = new t40();
        }
        synchronized (krd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override // l39
    public final Object get() {
        return this.a;
    }
}
