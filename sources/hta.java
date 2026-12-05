// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hta extends l1c {
    public final short c;
    public final short d;

    public hta(l1c l1cVar, int i, int i2) {
        super(l1cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // l1c
    public final void a(pk0 pk0Var, byte[] bArr) {
        pk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
