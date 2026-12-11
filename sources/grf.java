// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class grf extends krf {
    @Override // krf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(gp9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ah4.n(i, "Index > length: ", ", 47"));
    }

    @Override // krf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // krf
    public final int j() {
        return 47;
    }
}
