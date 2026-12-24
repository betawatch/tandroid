// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class bte extends ste {
    public final int d;
    public final int e;

    public bte(byte[] bArr, int i, int i2) {
        super(bArr);
        ste.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // ste
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nu9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // ste
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // ste
    public final int j() {
        return this.d;
    }

    @Override // ste
    public final int k() {
        return this.e;
    }

    @Override // ste
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
