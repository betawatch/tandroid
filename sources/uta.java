// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uta extends s1c {
    public final short c;
    public final short d;

    public uta(s1c s1cVar, int i, int i2) {
        super(s1cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // s1c
    public final void a(uk0 uk0Var, byte[] bArr) {
        uk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
