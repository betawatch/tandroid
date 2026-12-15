// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class fwe extends yxe {
    public final int e;
    public final int f;

    public fwe(byte[] bArr, int i, int i2) {
        super(bArr);
        yxe.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // yxe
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

    @Override // yxe
    public final int i() {
        return this.f;
    }

    @Override // yxe
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // yxe
    public final int m() {
        return this.e;
    }
}
