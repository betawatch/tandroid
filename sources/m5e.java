// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m5e extends h6e {
    public final int d;

    public m5e(int i, byte[] bArr) {
        super(bArr);
        h6e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // h6e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(cn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(z00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // h6e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // h6e
    public final int j() {
        return this.d;
    }
}
