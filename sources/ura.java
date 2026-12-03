// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ura extends vzb {
    public final short c;
    public final short d;

    public ura(vzb vzbVar, int i, int i2) {
        super(vzbVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // vzb
    public final void a(ok0 ok0Var, byte[] bArr) {
        ok0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
