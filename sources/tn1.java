// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ tn1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override // uu2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                zv1 zv1Var = this.b;
                if (intValue != 0) {
                    zv1Var.kd(true);
                    zv1Var.J(num.intValue(), 0, 0, 0, false, true);
                    break;
                } else {
                    zv1Var.A1 = 0;
                    zv1Var.kd(true);
                    zv1Var.getMessagesController().C3(zv1Var.l6, zv1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                zv1 zv1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = zv1Var2.B1 - 1;
                    zv1Var2.B1 = i;
                    if (i <= 0) {
                        zv1Var2.getMessagesController().B3(zv1Var2.l6, zv1Var2.c());
                    }
                    zv1Var2.jd(true);
                    zv1Var2.J(num2.intValue(), 0, 0, 0, false, true);
                    break;
                } else {
                    zv1Var2.B1 = 0;
                    zv1Var2.jd(true);
                    zv1Var2.getMessagesController().B3(zv1Var2.l6, zv1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zv1 zv1Var3 = this.b;
                zv1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    zv1Var3.N6();
                    break;
                }
                break;
        }
    }
}
