// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fpe extends wpe {
    public final int d;
    public final int e;

    public fpe(byte[] bArr, int i, int i2) {
        super(bArr);
        wpe.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // wpe
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ms9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // wpe
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // wpe
    public final int j() {
        return this.d;
    }

    @Override // wpe
    public final int k() {
        return this.e;
    }

    @Override // wpe
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
