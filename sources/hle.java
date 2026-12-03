// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hle extends yle {
    public final int d;
    public final int e;

    public hle(byte[] bArr, int i, int i2) {
        super(bArr);
        yle.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // yle
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(z00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // yle
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // yle
    public final int j() {
        return this.d;
    }

    @Override // yle
    public final int k() {
        return this.e;
    }

    @Override // yle
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
