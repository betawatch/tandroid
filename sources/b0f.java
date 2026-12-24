// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b0f extends u1f {
    public final int e;
    public final int f;

    public b0f(byte[] bArr, int i, int i2) {
        super(bArr);
        u1f.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // u1f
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

    @Override // u1f
    public final int i() {
        return this.f;
    }

    @Override // u1f
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // u1f
    public final int m() {
        return this.e;
    }
}
