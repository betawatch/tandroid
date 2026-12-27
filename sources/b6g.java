// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class b6g extends v6g {
    public final int d;

    public b6g(int i, byte[] bArr) {
        super(bArr);
        v6g.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // v6g
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ayb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // v6g
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // v6g
    public final int h() {
        return this.d;
    }
}
