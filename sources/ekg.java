// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ekg extends vkg {
    public final int d;
    public final int e;

    public ekg(byte[] bArr, int i, int i2) {
        super(bArr);
        vkg.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // vkg
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(uwb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // vkg
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // vkg
    public final int h() {
        return this.d;
    }

    @Override // vkg
    public final int k() {
        return this.e;
    }

    @Override // vkg
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
