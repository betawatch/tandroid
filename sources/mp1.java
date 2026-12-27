// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ mp1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // fy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                qx1 qx1Var = this.b;
                if (intValue != 0) {
                    qx1Var.Cd(true);
                    qx1Var.l(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    qx1Var.E1 = 0;
                    qx1Var.Cd(true);
                    qx1Var.getMessagesController().G3(qx1Var.q6, qx1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                qx1 qx1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = qx1Var2.F1 - 1;
                    qx1Var2.F1 = i;
                    if (i <= 0) {
                        qx1Var2.getMessagesController().F3(qx1Var2.q6, qx1Var2.c());
                    }
                    qx1Var2.Bd(true);
                    qx1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    qx1Var2.F1 = 0;
                    qx1Var2.Bd(true);
                    qx1Var2.getMessagesController().F3(qx1Var2.q6, qx1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                qx1 qx1Var3 = this.b;
                qx1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    qx1Var3.X6();
                    break;
                }
                break;
        }
    }
}
