// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class hse extends aue {
    public final int e;
    public final int f;

    public hse(byte[] bArr, int i, int i2) {
        super(bArr);
        aue.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // aue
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

    @Override // aue
    public final int i() {
        return this.f;
    }

    @Override // aue
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // aue
    public final int m() {
        return this.e;
    }
}
