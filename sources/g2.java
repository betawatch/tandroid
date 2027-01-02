// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class g2 extends y1 {
    public static final /* synthetic */ ya3 c;
    public static final /* synthetic */ ya3 d;
    public int a;
    public int b;

    static {
        u84 u84Var = new u84(g2.class, "AbstractFullBox.java");
        c = u84Var.e(u84Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = u84Var.e(u84Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = l1i.i(byteBuffer);
        this.b = l1i.a(byteBuffer.get()) + (l1i.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        op1.q(u84.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // y1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        op1.q(u84.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        o1i.f(this.a, byteBuffer);
        o1i.e(this.b, byteBuffer);
    }
}
