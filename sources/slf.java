// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class slf extends wlf {
    @Override // wlf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mk9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(te4.n(i, "Index > length: ", ", 47"));
    }

    @Override // wlf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // wlf
    public final int j() {
        return 47;
    }
}
