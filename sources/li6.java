// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li6 implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rl6 b;

    public /* synthetic */ li6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.b[rl6Var.a].e();
                rl6Var.y1(true, true);
                break;
            default:
                rl6Var.m0 = true;
                if (rl6Var.a != 0) {
                    rl6Var.J1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
