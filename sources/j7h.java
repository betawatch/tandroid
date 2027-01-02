// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j7h extends e8h {
    public final int d;

    public j7h(int i, byte[] bArr) {
        super(bArr);
        e8h.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // e8h
    public final byte c(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dja.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // e8h
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // e8h
    public final int h() {
        return this.d;
    }
}
