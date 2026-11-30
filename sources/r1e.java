// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r1e extends m2e {
    public final int d;

    public r1e(int i, byte[] bArr) {
        super(bArr);
        m2e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // m2e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ck9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // m2e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // m2e
    public final int j() {
        return this.d;
    }
}
