// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ltf extends ptf {
    @Override // ptf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(qs9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(jo4.n(i, "Index > length: ", ", 47"));
    }

    @Override // ptf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // ptf
    public final int j() {
        return 47;
    }
}
