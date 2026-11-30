// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ ui4 c;
    public static final /* synthetic */ ui4 d;
    public int a;
    public int b;

    static {
        d94 d94Var = new d94(h2.class, "AbstractFullBox.java");
        c = d94Var.e(d94Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = d94Var.e(d94Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = wse.i(byteBuffer);
        this.b = wse.a(byteBuffer.get()) + (wse.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        dp1.r(d94.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        dp1.r(d94.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        xse.f(this.a, byteBuffer);
        xse.e(this.b, byteBuffer);
    }
}
