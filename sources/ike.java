// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ike extends zke {
    public final int d;
    public final int e;

    public ike(byte[] bArr, int i, int i2) {
        super(bArr);
        zke.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // zke
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nm9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(m00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // zke
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // zke
    public final int j() {
        return this.d;
    }

    @Override // zke
    public final int k() {
        return this.e;
    }

    @Override // zke
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
