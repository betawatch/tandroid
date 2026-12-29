// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class umh extends noh {
    public final int e;
    public final int f;

    public umh(byte[] bArr, int i, int i2) {
        super(bArr);
        noh.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // noh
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

    @Override // noh
    public final int g() {
        return this.f;
    }

    @Override // noh
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // noh
    public final int m() {
        return this.e;
    }
}
