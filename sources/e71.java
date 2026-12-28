// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e71 extends g71 {
    public final int e;
    public final int f;

    public e71(byte[] bArr, int i, int i2) {
        super(bArr);
        g71.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // g71
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(emb.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // g71
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // g71
    public final int l() {
        return this.e;
    }

    @Override // g71
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // g71
    public final int size() {
        return this.f;
    }
}
