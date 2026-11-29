// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ tk3 c;
    public static final /* synthetic */ tk3 d;
    public int a;
    public int b;

    static {
        x94 x94Var = new x94(h2.class, "AbstractFullBox.java");
        c = x94Var.e(x94Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = x94Var.e(x94Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = jte.i(byteBuffer);
        this.b = jte.a(byteBuffer.get()) + (jte.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        bq1.r(x94.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        bq1.r(x94.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        mte.f(this.a, byteBuffer);
        mte.e(this.b, byteBuffer);
    }
}
