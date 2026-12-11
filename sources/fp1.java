// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp1 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xw0 d;

    public /* synthetic */ fp1(byte b, xw0 xw0Var, hw1 hw1Var, String str) {
        this.a = b;
        this.b = hw1Var;
        this.c = str;
        this.d = xw0Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xw0 xw0Var = this.d;
        String str = this.c;
        hw1 hw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        hw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        hw1Var.getMessagesController().m(str, true);
                    }
                    xw0Var.run();
                    v11.o(hw1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        hw1Var.getMessagesController().m(str, false);
                    }
                    xw0Var.run();
                    hw1Var.getParentActivity();
                    v11.p(str);
                    break;
                }
                break;
        }
    }
}
