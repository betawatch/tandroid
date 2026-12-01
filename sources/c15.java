// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c15 implements fnc {
    public int a;
    public final /* synthetic */ m14 b;
    public final /* synthetic */ k15 c;

    public c15(k15 k15Var, m14 m14Var) {
        this.c = k15Var;
        this.b = m14Var;
        this.a = m14Var.getScrollX();
    }

    @Override // fnc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // fnc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // fnc
    public final void a(int i) {
    }
}
