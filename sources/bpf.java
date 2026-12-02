// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
