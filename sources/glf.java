// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class glf extends klf {
    @Override // klf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ck9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(me4.n(i, "Index > length: ", ", 47"));
    }

    @Override // klf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // klf
    public final int j() {
        return 47;
    }
}
