// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
