// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class o4e extends j5e {
    public final int d;

    public o4e(int i, byte[] bArr) {
        super(bArr);
        j5e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // j5e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nm9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(m00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // j5e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // j5e
    public final int j() {
        return this.d;
    }
}
