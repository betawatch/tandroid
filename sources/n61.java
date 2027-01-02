// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n61 extends p61 {
    public final int e;
    public final int f;

    public n61(byte[] bArr, int i, int i2) {
        super(bArr);
        p61.g(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // p61
    public final byte c(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dja.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b50.h(i, i2, "Index > length: ", ", "));
    }

    @Override // p61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // p61
    public final int l() {
        return this.e;
    }

    @Override // p61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // p61
    public final int size() {
        return this.f;
    }
}
