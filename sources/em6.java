// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class em6 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kp6 b;

    public /* synthetic */ em6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.b[kp6Var.a].e();
                kp6Var.O1(true, true);
                break;
            default:
                kp6Var.r0 = true;
                if (kp6Var.a != 0) {
                    kp6Var.a2(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
