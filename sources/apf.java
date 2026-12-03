// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
