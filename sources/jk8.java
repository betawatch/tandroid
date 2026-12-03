// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jk8 extends km6 {
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public jk8(int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 > i || i6 + i4 > i2) {
            nf6.i("Crop rectangle does not fit within image data.");
            throw null;
        }
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    @Override // km6
    public final byte[] a() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        if (i == i3 && i2 == this.d) {
            return null;
        }
        int i4 = i * i2;
        byte[] bArr = new byte[i4];
        int i5 = (this.f * i3) + this.e;
        if (i == i3) {
            System.arraycopy(null, i5, bArr, 0, i4);
            throw null;
        }
        if (i2 <= 0) {
            return bArr;
        }
        System.arraycopy(null, i5, bArr, 0, i);
        throw null;
    }

    @Override // km6
    public final byte[] b(int i, byte[] bArr) {
        if (i < 0 || i >= this.b) {
            throw new IllegalArgumentException(cn9.k(i, "Requested row is outside the image: "));
        }
        int i2 = this.a;
        if (bArr == null || bArr.length < i2) {
            bArr = new byte[i2];
        }
        System.arraycopy(null, ((i + this.f) * this.c) + this.e, bArr, 0, i2);
        throw null;
    }
}
