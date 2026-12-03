// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bpf extends fpf {
    @Override // fpf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(jg4.n(i, "Index > length: ", ", 47"));
    }

    @Override // fpf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // fpf
    public final int j() {
        return 47;
    }
}
