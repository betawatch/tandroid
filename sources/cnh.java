// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cnh extends tnh {
    public final int d;
    public final int e;

    public cnh(byte[] bArr, int i, int i2) {
        super(bArr);
        tnh.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // tnh
    public final byte c(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dja.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // tnh
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // tnh
    public final int h() {
        return this.d;
    }

    @Override // tnh
    public final int k() {
        return this.e;
    }

    @Override // tnh
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
