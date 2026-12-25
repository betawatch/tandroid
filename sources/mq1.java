// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq1 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ jy0 d;

    public /* synthetic */ mq1(byte b, jy0 jy0Var, wx1 wx1Var, String str) {
        this.a = b;
        this.b = wx1Var;
        this.c = str;
        this.d = jy0Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        jy0 jy0Var = this.d;
        String str = this.c;
        wx1 wx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        wx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wx1Var.getMessagesController().m(str, false);
                    }
                    jy0Var.run();
                    wx1Var.getParentActivity();
                    k31.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        wx1Var.getMessagesController().m(str, true);
                    }
                    jy0Var.run();
                    k31.o(wx1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
