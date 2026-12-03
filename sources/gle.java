// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gle extends xle {
    public final int d;
    public final int e;

    public gle(byte[] bArr, int i, int i2) {
        super(bArr);
        xle.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // xle
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(cn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(z00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // xle
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // xle
    public final int j() {
        return this.d;
    }

    @Override // xle
    public final int k() {
        return this.e;
    }

    @Override // xle
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
