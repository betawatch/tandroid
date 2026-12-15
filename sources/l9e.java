// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l9e extends gae {
    public final int d;

    public l9e(int i, byte[] bArr) {
        super(bArr);
        gae.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // gae
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ms9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // gae
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // gae
    public final int j() {
        return this.d;
    }
}
