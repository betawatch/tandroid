// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u3b extends rcc {
    public final short c;
    public final short d;

    public u3b(rcc rccVar, int i, int i2) {
        super(rccVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // rcc
    public final void a(ll0 ll0Var, byte[] bArr) {
        ll0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
