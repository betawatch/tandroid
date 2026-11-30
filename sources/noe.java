// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class noe extends gqe {
    public final int e;
    public final int f;

    public noe(byte[] bArr, int i, int i2) {
        super(bArr);
        gqe.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // gqe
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

    @Override // gqe
    public final int i() {
        return this.f;
    }

    @Override // gqe
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // gqe
    public final int m() {
        return this.e;
    }
}
