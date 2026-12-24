// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class n9f extends gbf {
    public final int e;
    public final int f;

    public n9f(byte[] bArr, int i, int i2) {
        super(bArr);
        gbf.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // gbf
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // gbf
    public final int g() {
        return this.f;
    }

    @Override // gbf
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // gbf
    public final int m() {
        return this.e;
    }
}
