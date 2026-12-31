// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class t61 extends v61 {
    public final int e;
    public final int f;

    public t61(byte[] bArr, int i, int i2) {
        super(bArr);
        v61.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // v61
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(c50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // v61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // v61
    public final int l() {
        return this.e;
    }

    @Override // v61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // v61
    public final int size() {
        return this.f;
    }
}
