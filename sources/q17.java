// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class q17 implements f27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g27 b;
    public final /* synthetic */ long c;

    public /* synthetic */ q17(g27 g27Var, long j, byte b) {
        this.a = b;
        this.b = g27Var;
        this.c = j;
    }

    @Override // f27
    public final void a(l07 l07Var) {
        byte b = this.a;
        long j = this.c;
        g27 g27Var = this.b;
        switch (b) {
            case 0:
                n17 n17Var = g27Var.j;
                n17Var.t();
                n17Var.t.W((int) j);
                break;
            default:
                n17 n17Var2 = g27Var.j;
                n17Var2.t();
                n17Var2.t.f(j);
                break;
        }
    }
}
