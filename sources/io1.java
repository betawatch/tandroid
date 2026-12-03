// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ rv0 d;

    public /* synthetic */ io1(byte b, rv0 rv0Var, bw1 bw1Var, String str) {
        this.a = b;
        this.b = bw1Var;
        this.c = str;
        this.d = rv0Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rv0 rv0Var = this.d;
        String str = this.c;
        bw1 bw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        bw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        bw1Var.getMessagesController().m(str, true);
                    }
                    rv0Var.run();
                    k11.o(bw1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        bw1Var.getMessagesController().m(str, false);
                    }
                    rv0Var.run();
                    bw1Var.getParentActivity();
                    k11.p(str);
                    break;
                }
                break;
        }
    }
}
