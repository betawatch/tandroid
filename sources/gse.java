// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gse extends zte {
    public final int e;
    public final int f;

    public gse(byte[] bArr, int i, int i2) {
        super(bArr);
        zte.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // zte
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

    @Override // zte
    public final int i() {
        return this.f;
    }

    @Override // zte
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // zte
    public final int m() {
        return this.e;
    }
}
