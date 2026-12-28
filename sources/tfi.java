// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tfi extends xfi {
    @Override // xfi
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(emb.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(rh4.p(i, "Index > length: ", ", 47"));
    }

    @Override // xfi
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // xfi
    public final int h() {
        return 47;
    }
}
