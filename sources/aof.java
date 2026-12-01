// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class aof extends eof {
    @Override // eof
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mm9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(of4.o(i, "Index > length: ", ", 47"));
    }

    @Override // eof
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // eof
    public final int j() {
        return 47;
    }
}
