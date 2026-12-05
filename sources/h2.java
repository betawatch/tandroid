// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ qj4 c;
    public static final /* synthetic */ qj4 d;
    public int a;
    public int b;

    static {
        ua4 ua4Var = new ua4(h2.class, "AbstractFullBox.java");
        c = ua4Var.e(ua4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = ua4Var.e(ua4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = lye.i(byteBuffer);
        this.b = lye.a(byteBuffer.get()) + (lye.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        cq1.s(ua4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        cq1.s(ua4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        nye.f(this.a, byteBuffer);
        nye.e(this.b, byteBuffer);
    }
}
