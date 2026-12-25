// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class e8f extends x9f {
    public final int e;
    public final int f;

    public e8f(byte[] bArr, int i, int i2) {
        super(bArr);
        x9f.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // x9f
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

    @Override // x9f
    public final int g() {
        return this.f;
    }

    @Override // x9f
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // x9f
    public final int m() {
        return this.e;
    }
}
