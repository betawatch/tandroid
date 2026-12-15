// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ntf extends rtf {
    @Override // rtf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ss9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(jo4.n(i, "Index > length: ", ", 47"));
    }

    @Override // rtf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // rtf
    public final int j() {
        return 47;
    }
}
