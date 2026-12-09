// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class orf extends srf {
    @Override // srf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(op9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(bh4.n(i, "Index > length: ", ", 47"));
    }

    @Override // srf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // srf
    public final int j() {
        return 47;
    }
}
