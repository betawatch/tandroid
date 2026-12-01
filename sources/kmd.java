// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kmd implements ch1 {
    public final cjd a;

    public kmd(cjd cjdVar) {
        this.a = cjdVar;
    }

    @Override // ch1
    public final void a(yod yodVar) {
        w1f.i(yodVar, "channel must not be null");
    }

    @Override // ch1
    public final void b(yod yodVar) {
        w1f.i(yodVar, "channel must not be null");
    }

    @Override // ch1
    public final void c(yod yodVar) {
        w1f.i(yodVar, "channel must not be null");
    }

    @Override // ch1
    public final void d(yod yodVar) {
        w1f.i(yodVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && kmd.class == obj.getClass() && this.a == ((kmd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
