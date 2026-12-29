// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class do1 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ do1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                yv1 yv1Var = this.b;
                if (intValue != 0) {
                    yv1Var.Ed(true);
                    yv1Var.l(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    yv1Var.E1 = 0;
                    yv1Var.Ed(true);
                    yv1Var.getMessagesController().E3(yv1Var.q6, yv1Var.b());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                yv1 yv1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = yv1Var2.F1 - 1;
                    yv1Var2.F1 = i;
                    if (i <= 0) {
                        yv1Var2.getMessagesController().D3(yv1Var2.q6, yv1Var2.b());
                    }
                    yv1Var2.Dd(true);
                    yv1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    yv1Var2.F1 = 0;
                    yv1Var2.Dd(true);
                    yv1Var2.getMessagesController().D3(yv1Var2.q6, yv1Var2.b());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yv1 yv1Var3 = this.b;
                yv1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    yv1Var3.X6();
                    break;
                }
                break;
        }
    }
}
