// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class apf extends epf {
    @Override // epf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(cn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ig4.n(i, "Index > length: ", ", 47"));
    }

    @Override // epf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // epf
    public final int j() {
        return 47;
    }
}
