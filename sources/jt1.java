// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt1 b;

    public /* synthetic */ jt1(kt1 kt1Var, byte b) {
        this.a = b;
        this.b = kt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt1 kt1Var = this.b;
        switch (b) {
            case 0:
                ns1 ns1Var = kt1Var.I.a0;
                if (ns1Var != null) {
                    ns1Var.q1();
                    break;
                }
                break;
            default:
                ns1 ns1Var2 = kt1Var.I.a0;
                if (ns1Var2 != null) {
                    ns1Var2.U0 = false;
                    mz1 mz1Var = ns1Var2.V0;
                    if (mz1Var != null) {
                        mz1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
