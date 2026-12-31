// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class g2 extends y1 {
    public static final /* synthetic */ lh3 c;
    public static final /* synthetic */ lh3 d;
    public int a;
    public int b;

    static {
        ma4 ma4Var = new ma4(g2.class, "AbstractFullBox.java");
        c = ma4Var.e(ma4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = ma4Var.e(ma4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = i1i.i(byteBuffer);
        this.b = i1i.a(byteBuffer.get()) + (i1i.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        vp1.q(ma4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // y1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        vp1.q(ma4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        l1i.f(this.a, byteBuffer);
        l1i.e(this.b, byteBuffer);
    }
}
