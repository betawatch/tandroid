// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lpa extends y0f {
    public final short c;
    public final short d;

    public lpa(y0f y0fVar, int i, int i2) {
        super(y0fVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // y0f
    public final void a(hl0 hl0Var, byte[] bArr) {
        hl0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
