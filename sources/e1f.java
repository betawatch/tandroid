// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e1f extends v1f {
    public final int d;
    public final int e;

    public e1f(byte[] bArr, int i, int i2) {
        super(bArr);
        v1f.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // v1f
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(bxb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // v1f
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // v1f
    public final int h() {
        return this.d;
    }

    @Override // v1f
    public final int k() {
        return this.e;
    }

    @Override // v1f
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
