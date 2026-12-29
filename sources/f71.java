// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f71 extends h71 {
    public final int e;
    public final int f;

    public f71(byte[] bArr, int i, int i2) {
        super(bArr);
        h71.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // h71
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mob.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // h71
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // h71
    public final int l() {
        return this.e;
    }

    @Override // h71
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // h71
    public final int size() {
        return this.f;
    }
}
