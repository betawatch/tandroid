// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rua extends m2c {
    public final short c;
    public final short d;

    public rua(m2c m2cVar, int i, int i2) {
        super(m2cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // m2c
    public final void a(zk0 zk0Var, byte[] bArr) {
        zk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
