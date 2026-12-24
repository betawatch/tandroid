// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ tp1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // oy2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                int intValue = num.intValue();
                yx1 yx1Var = this.b;
                if (intValue != 0) {
                    yx1Var.xd(true);
                    yx1Var.l(num.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    yx1Var.E1 = 0;
                    yx1Var.xd(true);
                    yx1Var.getMessagesController().F3(yx1Var.p6, yx1Var.c());
                    break;
                }
            case 1:
                Integer num2 = (Integer) obj;
                int intValue2 = num2.intValue();
                yx1 yx1Var2 = this.b;
                if (intValue2 != 0) {
                    int i = yx1Var2.F1 - 1;
                    yx1Var2.F1 = i;
                    if (i <= 0) {
                        yx1Var2.getMessagesController().E3(yx1Var2.p6, yx1Var2.c());
                    }
                    yx1Var2.wd(true);
                    yx1Var2.l(num2.intValue(), 0, false, 0, true, 0);
                    break;
                } else {
                    yx1Var2.F1 = 0;
                    yx1Var2.wd(true);
                    yx1Var2.getMessagesController().E3(yx1Var2.p6, yx1Var2.c());
                    break;
                }
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yx1 yx1Var3 = this.b;
                yx1Var3.B7 = booleanValue;
                if (!booleanValue) {
                    yx1Var3.U6();
                    break;
                }
                break;
        }
    }
}
