// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o71 extends q71 {
    public final int e;
    public final int f;

    public o71(byte[] bArr, int i, int i2) {
        super(bArr);
        q71.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // q71
    public final byte f(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(le9.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y40.h(i, i2, "Index > length: ", ", "));
    }

    @Override // q71
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // q71
    public final int l() {
        return this.e;
    }

    @Override // q71
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // q71
    public final int size() {
        return this.f;
    }
}
