// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iwg extends dxg {
    public final int d;

    public iwg(int i, byte[] bArr) {
        super(bArr);
        dxg.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // dxg
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(emb.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // dxg
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // dxg
    public final int h() {
        return this.d;
    }
}
