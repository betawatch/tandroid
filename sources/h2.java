// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ gj4 c;
    public static final /* synthetic */ gj4 d;
    public int a;
    public int b;

    static {
        va4 va4Var = new va4(h2.class, "AbstractFullBox.java");
        c = va4Var.e(va4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = va4Var.e(va4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = uwe.i(byteBuffer);
        this.b = uwe.a(byteBuffer.get()) + (uwe.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        dq1.r(va4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        dq1.r(va4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        wwe.f(this.a, byteBuffer);
        wwe.e(this.b, byteBuffer);
    }
}
