// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fqe extends yre {
    public final int e;
    public final int f;

    public fqe(byte[] bArr, int i, int i2) {
        super(bArr);
        yre.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // yre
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

    @Override // yre
    public final int i() {
        return this.f;
    }

    @Override // yre
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // yre
    public final int m() {
        return this.e;
    }
}
