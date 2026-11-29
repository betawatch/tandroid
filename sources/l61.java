// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class l61 extends n61 {
    public final int e;
    public final int f;

    public l61(byte[] bArr, int i, int i2) {
        super(bArr);
        n61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // n61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mk9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // n61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // n61
    public final int l() {
        return this.e;
    }

    @Override // n61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // n61
    public final int size() {
        return this.f;
    }
}
