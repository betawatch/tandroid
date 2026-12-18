// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eke extends ale {
    public final int d;

    public eke(int i, byte[] bArr) {
        super(bArr);
        ale.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // ale
    public final byte f(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(le9.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y40.h(i, i2, "Index > length: ", ", "));
    }

    @Override // ale
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // ale
    public final int j() {
        return this.d;
    }
}
