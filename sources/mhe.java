// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mhe extends die {
    public final int d;
    public final int e;

    public mhe(byte[] bArr, int i, int i2) {
        super(bArr);
        die.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // die
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ck9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // die
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // die
    public final int j() {
        return this.d;
    }

    @Override // die
    public final int k() {
        return this.e;
    }

    @Override // die
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
