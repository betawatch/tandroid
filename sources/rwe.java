// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rwe extends kye {
    public final int e;
    public final int f;

    public rwe(byte[] bArr, int i, int i2) {
        super(bArr);
        kye.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // kye
    public final byte h(int i) {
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

    @Override // kye
    public final int i() {
        return this.f;
    }

    @Override // kye
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // kye
    public final int m() {
        return this.e;
    }
}
