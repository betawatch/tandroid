// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n2f extends e3f {
    public final int d;
    public final int e;

    public n2f(byte[] bArr, int i, int i2) {
        super(bArr);
        e3f.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // e3f
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dg9.m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // e3f
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // e3f
    public final int h() {
        return this.d;
    }

    @Override // e3f
    public final int k() {
        return this.e;
    }

    @Override // e3f
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
