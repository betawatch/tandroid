// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
