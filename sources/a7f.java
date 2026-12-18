// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class a7f extends t8f {
    public final int e;
    public final int f;

    public a7f(byte[] bArr, int i, int i2) {
        super(bArr);
        t8f.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // t8f
    public final byte f(int i) {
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

    @Override // t8f
    public final int g() {
        return this.f;
    }

    @Override // t8f
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // t8f
    public final int m() {
        return this.e;
    }
}
