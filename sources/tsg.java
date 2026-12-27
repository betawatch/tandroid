// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tsg extends mug {
    public final int e;
    public final int f;

    public tsg(byte[] bArr, int i, int i2) {
        super(bArr);
        mug.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // mug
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

    @Override // mug
    public final int g() {
        return this.f;
    }

    @Override // mug
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // mug
    public final int m() {
        return this.e;
    }
}
