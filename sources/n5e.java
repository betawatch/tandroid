// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class n5e extends i6e {
    public final int d;

    public n5e(int i, byte[] bArr) {
        super(bArr);
        i6e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // i6e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(z00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // i6e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // i6e
    public final int j() {
        return this.d;
    }
}
