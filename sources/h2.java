// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ xu4 c;
    public static final /* synthetic */ xu4 d;
    public int a;
    public int b;

    static {
        ya4 ya4Var = new ya4(h2.class, "AbstractFullBox.java");
        c = ya4Var.e(ya4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = ya4Var.e(ya4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = pye.i(byteBuffer);
        this.b = pye.a(byteBuffer.get()) + (pye.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        iq1.s(ya4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        iq1.s(ya4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        rye.f(this.a, byteBuffer);
        rye.e(this.b, byteBuffer);
    }
}
