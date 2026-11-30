// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ yj3 c;
    public static final /* synthetic */ yj3 d;
    public int a;
    public int b;

    static {
        f94 f94Var = new f94(h2.class, "AbstractFullBox.java");
        c = f94Var.e(f94Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = f94Var.e(f94Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = tue.i(byteBuffer);
        this.b = tue.a(byteBuffer.get()) + (tue.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        dp1.r(f94.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        dp1.r(f94.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        uue.f(this.a, byteBuffer);
        uue.e(this.b, byteBuffer);
    }
}
