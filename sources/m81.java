// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class m81 extends o81 {
    public final int e;
    public final int f;

    public m81(byte[] bArr, int i, int i2) {
        super(bArr);
        o81.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // o81
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(bxb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // o81
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // o81
    public final int l() {
        return this.e;
    }

    @Override // o81
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // o81
    public final int size() {
        return this.f;
    }
}
