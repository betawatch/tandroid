// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m4g extends h5g {
    public final int d;

    public m4g(int i, byte[] bArr) {
        super(bArr);
        h5g.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // h5g
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(uwb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // h5g
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // h5g
    public final int h() {
        return this.d;
    }
}
