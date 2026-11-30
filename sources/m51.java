// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class m51 extends o51 {
    public final int e;
    public final int f;

    public m51(byte[] bArr, int i, int i2) {
        super(bArr);
        o51.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // o51
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(jl9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // o51
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // o51
    public final int l() {
        return this.e;
    }

    @Override // o51
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // o51
    public final int size() {
        return this.f;
    }
}
