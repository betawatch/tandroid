// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class egc extends UnsupportedOperationException {
    public final bb4 a;

    public egc(bb4 bb4Var) {
        this.a = bb4Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
