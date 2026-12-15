// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rpe extends iqe {
    public final int d;
    public final int e;

    public rpe(byte[] bArr, int i, int i2) {
        super(bArr);
        iqe.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // iqe
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(qs9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // iqe
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // iqe
    public final int j() {
        return this.d;
    }

    @Override // iqe
    public final int k() {
        return this.e;
    }

    @Override // iqe
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
