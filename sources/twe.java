// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class twe extends mye {
    public final int e;
    public final int f;

    public twe(byte[] bArr, int i, int i2) {
        super(bArr);
        mye.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // mye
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

    @Override // mye
    public final int i() {
        return this.f;
    }

    @Override // mye
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // mye
    public final int m() {
        return this.e;
    }
}
