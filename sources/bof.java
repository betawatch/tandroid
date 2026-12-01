// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bof extends fof {
    @Override // fof
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nm9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(nf4.o(i, "Index > length: ", ", 47"));
    }

    @Override // fof
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // fof
    public final int j() {
        return 47;
    }
}
