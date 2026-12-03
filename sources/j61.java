// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class j61 extends l61 {
    public final int e;
    public final int f;

    public j61(byte[] bArr, int i, int i2) {
        super(bArr);
        l61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // l61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dn9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(z00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // l61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // l61
    public final int l() {
        return this.e;
    }

    @Override // l61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // l61
    public final int size() {
        return this.f;
    }
}
