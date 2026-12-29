// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ufh extends lgh {
    public final int d;
    public final int e;

    public ufh(byte[] bArr, int i, int i2) {
        super(bArr);
        lgh.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // lgh
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mob.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // lgh
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // lgh
    public final int h() {
        return this.d;
    }

    @Override // lgh
    public final int k() {
        return this.e;
    }

    @Override // lgh
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
