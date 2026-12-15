// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tpe extends kqe {
    public final int d;
    public final int e;

    public tpe(byte[] bArr, int i, int i2) {
        super(bArr);
        kqe.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // kqe
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ss9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // kqe
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // kqe
    public final int j() {
        return this.d;
    }

    @Override // kqe
    public final int k() {
        return this.e;
    }

    @Override // kqe
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
