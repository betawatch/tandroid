// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class t7e extends o8e {
    public final int d;

    public t7e(int i, byte[] bArr) {
        super(bArr);
        o8e.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // o8e
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(gp9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // o8e
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // o8e
    public final int j() {
        return this.d;
    }
}
