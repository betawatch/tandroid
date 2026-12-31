// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iuh extends bwh {
    public final int e;
    public final int f;

    public iuh(byte[] bArr, int i, int i2) {
        super(bArr);
        bwh.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // bwh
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

    @Override // bwh
    public final int g() {
        return this.f;
    }

    @Override // bwh
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // bwh
    public final int m() {
        return this.e;
    }
}
