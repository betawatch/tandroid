// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ume extends pne {
    public final int d;

    public ume(int i, byte[] bArr) {
        super(bArr);
        pne.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // pne
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dg9.m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // pne
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // pne
    public final int h() {
        return this.d;
    }
}
