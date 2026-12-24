// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ gm3 c;
    public static final /* synthetic */ gm3 d;
    public int a;
    public int b;

    static {
        pb4 pb4Var = new pb4(h2.class, "AbstractFullBox.java");
        c = pb4Var.e(pb4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = pb4Var.e(pb4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
    }

    @Override // z1
    public void _parseDetails(ByteBuffer byteBuffer) {
        f(byteBuffer);
    }

    public final int d() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.b;
    }

    public final int e() {
        if (!this.isParsed) {
            parseDetails();
        }
        return this.a;
    }

    public final void f(ByteBuffer byteBuffer) {
        this.a = p4f.i(byteBuffer);
        this.b = p4f.a(byteBuffer.get()) + (p4f.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        xr1.s(pb4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        xr1.s(pb4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        r4f.f(this.a, byteBuffer);
        r4f.e(this.b, byteBuffer);
    }
}
