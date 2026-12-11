// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mue extends fwe {
    public final int e;
    public final int f;

    public mue(byte[] bArr, int i, int i2) {
        super(bArr);
        fwe.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // fwe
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

    @Override // fwe
    public final int i() {
        return this.f;
    }

    @Override // fwe
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // fwe
    public final int m() {
        return this.e;
    }
}
