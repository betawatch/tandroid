// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class q7h extends l8h {
    public final int d;

    public q7h(int i, byte[] bArr) {
        super(bArr);
        l8h.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // l8h
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(c50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // l8h
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // l8h
    public final int h() {
        return this.d;
    }
}
