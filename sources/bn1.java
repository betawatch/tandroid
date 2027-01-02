// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn1 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;

    public /* synthetic */ bn1(ku1 ku1Var, byte b) {
        this.a = b;
        this.b = ku1Var;
    }

    @Override // dt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                ku1 ku1Var = this.b;
                if (intValue != 0) {
                    ku1Var.Ed(true);
                    ku1Var.m(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    ku1Var.E1 = 0;
                    ku1Var.Ed(true);
                    ku1Var.getMessagesController().E3(ku1Var.q6, ku1Var.b());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                ku1 ku1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = ku1Var2.F1 - 1;
                    ku1Var2.F1 = i;
                    if (i <= 0) {
                        ku1Var2.getMessagesController().D3(ku1Var2.q6, ku1Var2.b());
                    }
                    ku1Var2.Dd(true);
                    ku1Var2.m(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    ku1Var2.F1 = 0;
                    ku1Var2.Dd(true);
                    ku1Var2.getMessagesController().D3(ku1Var2.q6, ku1Var2.b());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ku1 ku1Var3 = this.b;
                ku1Var3.C7 = booleanValue;
                if (!booleanValue) {
                    ku1Var3.X6();
                    break;
                }
                break;
        }
    }
}
