// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a8e extends v8e {
    public final int d;

    public a8e(int i, byte[] bArr) {
        super(bArr);
        v8e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // v8e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(op9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(k10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // v8e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // v8e
    public final int j() {
        return this.d;
    }
}
