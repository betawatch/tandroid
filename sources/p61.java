// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class p61 extends r61 {
    public final int e;
    public final int f;

    public p61(byte[] bArr, int i, int i2) {
        super(bArr);
        r61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // r61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(to9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(f10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // r61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // r61
    public final int l() {
        return this.e;
    }

    @Override // r61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // r61
    public final int size() {
        return this.f;
    }
}
