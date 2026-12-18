// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t3g extends x3g {
    @Override // x3g
    public final byte f(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(le9.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(nk4.p(i, "Index > length: ", ", 47"));
    }

    @Override // x3g
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // x3g
    public final int j() {
        return 47;
    }
}
