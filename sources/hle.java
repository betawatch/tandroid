// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
