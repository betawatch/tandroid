// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k4b extends owd {
    public final short c;
    public final short d;

    public k4b(owd owdVar, int i, int i2) {
        super(owdVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // owd
    public final void a(im0 im0Var, byte[] bArr) {
        im0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
