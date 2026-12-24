// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                ps1 ps1Var = kt1Var.I.b0;
                if (ps1Var != null) {
                    ps1Var.U0 = false;
                    mz1 mz1Var = ps1Var.V0;
                    if (mz1Var != null) {
                        mz1Var.s(false);
                        break;
                    }
                }
                break;
            default:
                ps1 ps1Var2 = kt1Var.I.b0;
                if (ps1Var2 != null) {
                    ps1Var2.o1();
                    break;
                }
                break;
        }
    }
}
