// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class g2 extends y1 {
    public static final /* synthetic */ yo4 c;
    public static final /* synthetic */ yo4 d;
    public int a;
    public int b;

    static {
        bg4 bg4Var = new bg4(g2.class, "AbstractFullBox.java");
        c = bg4Var.e(bg4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = bg4Var.e(bg4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
    }

    @Override // y1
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
        this.a = owg.i(byteBuffer);
        this.b = owg.a(byteBuffer.get()) + (owg.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        wr1.q(bg4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // y1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        wr1.q(bg4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        swg.f(this.a, byteBuffer);
        swg.e(this.b, byteBuffer);
    }
}
