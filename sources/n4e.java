// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n4e extends i5e {
    public final int d;

    public n4e(int i, byte[] bArr) {
        super(bArr);
        i5e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // i5e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mm9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(m00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // i5e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // i5e
    public final int j() {
        return this.d;
    }
}
