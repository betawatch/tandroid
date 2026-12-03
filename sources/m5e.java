// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class m5e extends h6e {
    public final int d;

    public m5e(int i, byte[] bArr) {
        super(bArr);
        h6e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // h6e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ep9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // h6e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // h6e
    public final int j() {
        return this.d;
    }
}
