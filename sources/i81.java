// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class i81 extends k81 {
    public final int e;
    public final int f;

    public i81(byte[] bArr, int i, int i2) {
        super(bArr);
        k81.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // k81
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ayb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(w50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // k81
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // k81
    public final int l() {
        return this.e;
    }

    @Override // k81
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // k81
    public final int size() {
        return this.f;
    }
}
