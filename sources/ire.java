// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ire extends bte {
    public final int e;
    public final int f;

    public ire(byte[] bArr, int i, int i2) {
        super(bArr);
        bte.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // bte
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

    @Override // bte
    public final int i() {
        return this.f;
    }

    @Override // bte
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // bte
    public final int m() {
        return this.e;
    }
}
