// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tlg extends kmg {
    public final int d;
    public final int e;

    public tlg(byte[] bArr, int i, int i2) {
        super(bArr);
        kmg.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // kmg
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ayb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // kmg
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // kmg
    public final int h() {
        return this.d;
    }

    @Override // kmg
    public final int k() {
        return this.e;
    }

    @Override // kmg
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
