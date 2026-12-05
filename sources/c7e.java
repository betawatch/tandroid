// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class c7e extends x7e {
    public final int d;

    public c7e(int i, byte[] bArr) {
        super(bArr);
        x7e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // x7e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(io9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // x7e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // x7e
    public final int j() {
        return this.d;
    }
}
