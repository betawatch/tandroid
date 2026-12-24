// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class hde extends cee {
    public final int d;

    public hde(int i, byte[] bArr) {
        super(bArr);
        cee.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // cee
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nu9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // cee
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // cee
    public final int j() {
        return this.d;
    }
}
