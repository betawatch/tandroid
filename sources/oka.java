// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oka extends c1f {
    public final short c;
    public final short d;

    public oka(c1f c1fVar, int i, int i2) {
        super(c1fVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // c1f
    public final void a(fl0 fl0Var, byte[] bArr) {
        fl0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
