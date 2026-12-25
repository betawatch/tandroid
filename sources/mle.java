// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mle extends gme {
    public final int d;

    public mle(int i, byte[] bArr) {
        super(bArr);
        gme.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // gme
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(bxb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // gme
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // gme
    public final int h() {
        return this.d;
    }
}
