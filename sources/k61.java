// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class k61 extends m61 {
    public final int e;
    public final int f;

    public k61(byte[] bArr, int i, int i2) {
        super(bArr);
        m61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // m61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(io9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // m61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // m61
    public final int l() {
        return this.e;
    }

    @Override // m61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // m61
    public final int size() {
        return this.f;
    }
}
