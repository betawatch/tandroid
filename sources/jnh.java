// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jnh extends znh {
    public final int d;
    public final int e;

    public jnh(byte[] bArr, int i, int i2) {
        super(bArr);
        znh.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // znh
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(c50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // znh
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // znh
    public final int h() {
        return this.d;
    }

    @Override // znh
    public final int k() {
        return this.e;
    }

    @Override // znh
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
