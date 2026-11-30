// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m51 extends o51 {
    public final int e;
    public final int f;

    public m51(byte[] bArr, int i, int i2) {
        super(bArr);
        o51.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // o51
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ck9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // o51
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // o51
    public final int l() {
        return this.e;
    }

    @Override // o51
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // o51
    public final int size() {
        return this.f;
    }
}
