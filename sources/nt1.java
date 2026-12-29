// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot1 b;

    public /* synthetic */ nt1(ot1 ot1Var, byte b) {
        this.a = b;
        this.b = ot1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot1 ot1Var = this.b;
        switch (b) {
            case 0:
                ts1 ts1Var = ot1Var.L.e0;
                if (ts1Var != null) {
                    ts1Var.X0 = false;
                    pz1 pz1Var = ts1Var.Y0;
                    if (pz1Var != null) {
                        pz1Var.s(false);
                        break;
                    }
                }
                break;
            default:
                ts1 ts1Var2 = ot1Var.L.e0;
                if (ts1Var2 != null) {
                    ts1Var2.u1();
                    break;
                }
                break;
        }
    }
}
