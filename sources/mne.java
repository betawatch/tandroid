// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class mne extends doe {
    public final int d;
    public final int e;

    public mne(byte[] bArr, int i, int i2) {
        super(bArr);
        doe.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // doe
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(gp9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // doe
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // doe
    public final int j() {
        return this.d;
    }

    @Override // doe
    public final int k() {
        return this.e;
    }

    @Override // doe
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
