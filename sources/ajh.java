// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ajh extends tkh {
    public final int e;
    public final int f;

    public ajh(byte[] bArr, int i, int i2) {
        super(bArr);
        tkh.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // tkh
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

    @Override // tkh
    public final int g() {
        return this.f;
    }

    @Override // tkh
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // tkh
    public final int m() {
        return this.e;
    }
}
