// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class buh extends uvh {
    public final int e;
    public final int f;

    public buh(byte[] bArr, int i, int i2) {
        super(bArr);
        uvh.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // uvh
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

    @Override // uvh
    public final int g() {
        return this.f;
    }

    @Override // uvh
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // uvh
    public final int m() {
        return this.e;
    }
}
