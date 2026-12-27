// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h81 extends j81 {
    public final int e;
    public final int f;

    public h81(byte[] bArr, int i, int i2) {
        super(bArr);
        j81.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // j81
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(uwb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // j81
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // j81
    public final int l() {
        return this.e;
    }

    @Override // j81
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // j81
    public final int size() {
        return this.f;
    }
}
