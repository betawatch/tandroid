// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fra extends dzb {
    public final short c;
    public final short d;

    public fra(dzb dzbVar, int i, int i2) {
        super(dzbVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // dzb
    public final void a(bk0 bk0Var, byte[] bArr) {
        bk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
