// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h7e extends c8e {
    public final int d;

    public h7e(int i, byte[] bArr) {
        super(bArr);
        c8e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // c8e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(to9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(f10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // c8e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // c8e
    public final int j() {
        return this.d;
    }
}
