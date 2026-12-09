// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo1 implements vv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;

    public /* synthetic */ eo1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override // vv2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                kw1 kw1Var = this.b;
                if (intValue != 0) {
                    kw1Var.ld(true);
                    kw1Var.k(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    kw1Var.A1 = 0;
                    kw1Var.ld(true);
                    kw1Var.getMessagesController().B3(kw1Var.l6, kw1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                kw1 kw1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = kw1Var2.B1 - 1;
                    kw1Var2.B1 = i;
                    if (i <= 0) {
                        kw1Var2.getMessagesController().A3(kw1Var2.l6, kw1Var2.c());
                    }
                    kw1Var2.kd(true);
                    kw1Var2.k(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    kw1Var2.B1 = 0;
                    kw1Var2.kd(true);
                    kw1Var2.getMessagesController().A3(kw1Var2.l6, kw1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                kw1 kw1Var3 = this.b;
                kw1Var3.x7 = booleanValue;
                if (!booleanValue) {
                    kw1Var3.N6();
                    break;
                }
                break;
        }
    }
}
