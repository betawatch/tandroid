// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f25 implements tpc {
    public int a;
    public final /* synthetic */ h24 b;
    public final /* synthetic */ n25 c;

    public f25(n25 n25Var, h24 h24Var) {
        this.c = n25Var;
        this.b = h24Var;
        this.a = h24Var.getScrollX();
    }

    @Override // tpc
    public final void b(float f, int i, int i2) {
        int scrollX = this.b.getScrollX();
        this.c.h(scrollX - this.a, 0);
        this.a = scrollX;
    }

    @Override // tpc
    public final void c(int i) {
        this.c.g++;
    }

    @Override // tpc
    public final void a(int i) {
    }
}
