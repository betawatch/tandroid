// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c0h extends x0h {
    public final int d;

    public c0h(int i, byte[] bArr) {
        super(bArr);
        x0h.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // x0h
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mob.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(h50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // x0h
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // x0h
    public final int h() {
        return this.d;
    }
}
