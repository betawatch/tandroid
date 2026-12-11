// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q35 implements kqc {
    public int a;
    public final /* synthetic */ n24 b;
    public final /* synthetic */ y35 c;

    public q35(y35 y35Var, n24 n24Var) {
        this.c = y35Var;
        this.b = n24Var;
        this.a = n24Var.getScrollX();
    }

    @Override // kqc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // kqc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // kqc
    public final void a(int i) {
    }
}
