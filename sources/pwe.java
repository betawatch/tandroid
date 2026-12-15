// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pwe extends iye {
    public final int e;
    public final int f;

    public pwe(byte[] bArr, int i, int i2) {
        super(bArr);
        iye.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // iye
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

    @Override // iye
    public final int i() {
        return this.f;
    }

    @Override // iye
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // iye
    public final int m() {
        return this.e;
    }
}
