// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ fj4 c;
    public static final /* synthetic */ fj4 d;
    public int a;
    public int b;

    static {
        bb4 bb4Var = new bb4(h2.class, "AbstractFullBox.java");
        c = bb4Var.e(bb4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = bb4Var.e(bb4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = cze.i(byteBuffer);
        this.b = cze.a(byteBuffer.get()) + (cze.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        kq1.s(bb4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        kq1.s(bb4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        dze.f(this.a, byteBuffer);
        dze.e(this.b, byteBuffer);
    }
}
