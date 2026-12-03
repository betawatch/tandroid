// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class apf extends epf {
    @Override // epf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ep9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(en4.n(i, "Index > length: ", ", 47"));
    }

    @Override // epf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // epf
    public final int j() {
        return 47;
    }
}
