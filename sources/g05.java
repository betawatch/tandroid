// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g05 implements flc {
    public int a;
    public final /* synthetic */ i14 b;
    public final /* synthetic */ o05 c;

    public g05(o05 o05Var, i14 i14Var) {
        this.c = o05Var;
        this.b = i14Var;
        this.a = i14Var.getScrollX();
    }

    @Override // flc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // flc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // flc
    public final void a(int i) {
    }
}
