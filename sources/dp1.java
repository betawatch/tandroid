// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements vmc {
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

    @Override // vmc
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
