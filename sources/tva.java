// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tva extends y3c {
    public final short c;
    public final short d;

    public tva(y3c y3cVar, int i, int i2) {
        super(y3cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // y3c
    public final void a(al0 al0Var, byte[] bArr) {
        al0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
