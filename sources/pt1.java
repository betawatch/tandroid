// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qt1 b;

    public /* synthetic */ pt1(qt1 qt1Var, byte b) {
        this.a = b;
        this.b = qt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qt1 qt1Var = this.b;
        switch (b) {
            case 0:
                ts1 ts1Var = qt1Var.I.a0;
                if (ts1Var != null) {
                    ts1Var.n1();
                    break;
                }
                break;
            default:
                ts1 ts1Var2 = qt1Var.I.a0;
                if (ts1Var2 != null) {
                    ts1Var2.U0 = false;
                    tz1 tz1Var = ts1Var2.V0;
                    if (tz1Var != null) {
                        tz1Var.t(false);
                        break;
                    }
                }
                break;
        }
    }
}
