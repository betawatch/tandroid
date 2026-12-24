// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o81 extends q81 {
    public final int e;
    public final int f;

    public o81(byte[] bArr, int i, int i2) {
        super(bArr);
        q81.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // q81
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dg9.m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // q81
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // q81
    public final int l() {
        return this.e;
    }

    @Override // q81
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // q81
    public final int size() {
        return this.f;
    }
}
