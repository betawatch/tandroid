// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ppe extends gqe {
    public final int d;
    public final int e;

    public ppe(byte[] bArr, int i, int i2) {
        super(bArr);
        gqe.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // gqe
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ps9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // gqe
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // gqe
    public final int j() {
        return this.d;
    }

    @Override // gqe
    public final int k() {
        return this.e;
    }

    @Override // gqe
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
