// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e2e extends z2e {
    public final int d;

    public e2e(int i, byte[] bArr) {
        super(bArr);
        z2e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // z2e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mk9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // z2e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // z2e
    public final int j() {
        return this.d;
    }
}
