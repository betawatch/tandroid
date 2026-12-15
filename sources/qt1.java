// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt1 b;

    public /* synthetic */ qt1(rt1 rt1Var, byte b) {
        this.a = b;
        this.b = rt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rt1 rt1Var = this.b;
        switch (b) {
            case 0:
                ws1 ws1Var = rt1Var.I.a0;
                if (ws1Var != null) {
                    ws1Var.n1();
                    break;
                }
                break;
            default:
                ws1 ws1Var2 = rt1Var.I.a0;
                if (ws1Var2 != null) {
                    ws1Var2.U0 = false;
                    tz1 tz1Var = ws1Var2.V0;
                    if (tz1Var != null) {
                        tz1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
