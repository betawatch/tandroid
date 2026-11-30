// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fje extends wje {
    public final int d;
    public final int e;

    public fje(byte[] bArr, int i, int i2) {
        super(bArr);
        wje.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // wje
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(jl9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // wje
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // wje
    public final int j() {
        return this.d;
    }

    @Override // wje
    public final int k() {
        return this.e;
    }

    @Override // wje
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
