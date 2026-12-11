// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class u61 extends w61 {
    public final int e;
    public final int f;

    public u61(byte[] bArr, int i, int i2) {
        super(bArr);
        w61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // w61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(gp9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // w61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // w61
    public final int l() {
        return this.e;
    }

    @Override // w61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // w61
    public final int size() {
        return this.f;
    }
}
