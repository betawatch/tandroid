// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class j61 extends l61 {
    public final int e;
    public final int f;

    public j61(byte[] bArr, int i, int i2) {
        super(bArr);
        l61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // l61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(cn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(z00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // l61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // l61
    public final int l() {
        return this.e;
    }

    @Override // l61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // l61
    public final int size() {
        return this.f;
    }
}
