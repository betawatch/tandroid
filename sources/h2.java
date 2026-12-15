// default package

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class h2 extends z1 {
    public static final /* synthetic */ yl4 c;
    public static final /* synthetic */ yl4 d;
    public int a;
    public int b;

    static {
        sb4 sb4Var = new sb4(h2.class, "AbstractFullBox.java");
        c = sb4Var.e(sb4Var.d("setVersion", "com.googlecode.mp4parser.AbstractFullBox", "int", "version", "void"));
        d = sb4Var.e(sb4Var.d("setFlags", "com.googlecode.mp4parser.AbstractFullBox", "int", "flags", "void"));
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
        this.a = i1f.i(byteBuffer);
        this.b = i1f.a(byteBuffer.get()) + (i1f.f(byteBuffer) << 8);
    }

    public final void g(int i) {
        ds1.s(sb4.c(d, this, this, new Integer(i)));
        this.b = i;
    }

    @Override // z1
    public void getContent(ByteBuffer byteBuffer) {
        i(byteBuffer);
    }

    public final void h() {
        ds1.s(sb4.c(c, this, this, new Integer(1)));
        this.a = 1;
    }

    public final void i(ByteBuffer byteBuffer) {
        j1f.f(this.a, byteBuffer);
        j1f.e(this.b, byteBuffer);
    }
}
