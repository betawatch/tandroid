// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
