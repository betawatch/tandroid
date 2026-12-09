// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q35 implements uqc {
    public int a;
    public final /* synthetic */ p24 b;
    public final /* synthetic */ y35 c;

    public q35(y35 y35Var, p24 p24Var) {
        this.c = y35Var;
        this.b = p24Var;
        this.a = p24Var.getScrollX();
    }

    @Override // uqc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // uqc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // uqc
    public final void a(int i) {
    }
}
