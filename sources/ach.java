// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ach extends rch {
    public final int d;
    public final int e;

    public ach(byte[] bArr, int i, int i2) {
        super(bArr);
        rch.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // rch
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(emb.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // rch
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // rch
    public final int h() {
        return this.d;
    }

    @Override // rch
    public final int k() {
        return this.e;
    }

    @Override // rch
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
