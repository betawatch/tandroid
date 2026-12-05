// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class j27 implements x27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y27 b;
    public final /* synthetic */ long c;

    public /* synthetic */ j27(y27 y27Var, long j, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = j;
    }

    @Override // x27
    public final void a(f17 f17Var) {
        byte b = this.a;
        long j = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                g27 g27Var = y27Var.j;
                g27Var.t();
                g27Var.t.W((int) j);
                break;
            default:
                g27 g27Var2 = y27Var.j;
                g27Var2.t();
                g27Var2.t.d(j);
                break;
        }
    }
}
