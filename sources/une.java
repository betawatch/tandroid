// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class une extends loe {
    public final int d;
    public final int e;

    public une(byte[] bArr, int i, int i2) {
        super(bArr);
        loe.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // loe
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(op9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(k10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // loe
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // loe
    public final int j() {
        return this.d;
    }

    @Override // loe
    public final int k() {
        return this.e;
    }

    @Override // loe
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
