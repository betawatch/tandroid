// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class k3e extends f4e {
    public final int d;

    public k3e(int i, byte[] bArr) {
        super(bArr);
        f4e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // f4e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(jl9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // f4e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // f4e
    public final int j() {
        return this.d;
    }
}
