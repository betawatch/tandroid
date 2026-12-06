// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bne extends sne {
    public final int d;
    public final int e;

    public bne(byte[] bArr, int i, int i2) {
        super(bArr);
        sne.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // sne
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(to9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(f10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // sne
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // sne
    public final int j() {
        return this.d;
    }

    @Override // sne
    public final int k() {
        return this.e;
    }

    @Override // sne
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
