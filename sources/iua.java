// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iua extends bpe {
    public final short c;
    public final short d;

    public iua(bpe bpeVar, int i, int i2) {
        super(bpeVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // bpe
    public final void a(nl0 nl0Var, byte[] bArr) {
        nl0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
