// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np1 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ np1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // gy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                rx1 rx1Var = this.b;
                if (intValue != 0) {
                    rx1Var.Cd(true);
                    rx1Var.l(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    rx1Var.E1 = 0;
                    rx1Var.Cd(true);
                    rx1Var.getMessagesController().G3(rx1Var.q6, rx1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                rx1 rx1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = rx1Var2.F1 - 1;
                    rx1Var2.F1 = i;
                    if (i <= 0) {
                        rx1Var2.getMessagesController().F3(rx1Var2.q6, rx1Var2.c());
                    }
                    rx1Var2.Bd(true);
                    rx1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    rx1Var2.F1 = 0;
                    rx1Var2.Bd(true);
                    rx1Var2.getMessagesController().F3(rx1Var2.q6, rx1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                rx1 rx1Var3 = this.b;
                rx1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    rx1Var3.X6();
                    break;
                }
                break;
        }
    }
}
