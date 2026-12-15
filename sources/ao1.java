// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao1 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ ao1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                gw1 gw1Var = this.b;
                if (intValue != 0) {
                    gw1Var.kd(true);
                    gw1Var.k(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    gw1Var.A1 = 0;
                    gw1Var.kd(true);
                    gw1Var.getMessagesController().B3(gw1Var.l6, gw1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                gw1 gw1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = gw1Var2.B1 - 1;
                    gw1Var2.B1 = i;
                    if (i <= 0) {
                        gw1Var2.getMessagesController().A3(gw1Var2.l6, gw1Var2.c());
                    }
                    gw1Var2.jd(true);
                    gw1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    gw1Var2.B1 = 0;
                    gw1Var2.jd(true);
                    gw1Var2.getMessagesController().A3(gw1Var2.l6, gw1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                gw1 gw1Var3 = this.b;
                gw1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    gw1Var3.M6();
                    break;
                }
                break;
        }
    }
}
