// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xw0 d;

    public /* synthetic */ dp1(byte b, xw0 xw0Var, gw1 gw1Var, String str) {
        this.a = b;
        this.b = gw1Var;
        this.c = str;
        this.d = xw0Var;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xw0 xw0Var = this.d;
        String str = this.c;
        gw1 gw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        gw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        gw1Var.getMessagesController().m(str, true);
                    }
                    xw0Var.run();
                    v11.o(gw1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        gw1Var.getMessagesController().m(str, false);
                    }
                    xw0Var.run();
                    gw1Var.getParentActivity();
                    v11.p(str);
                    break;
                }
                break;
        }
    }
}
