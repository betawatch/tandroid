// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ lx0 d;

    public /* synthetic */ qp1(byte b, lx0 lx0Var, zw1 zw1Var, String str) {
        this.a = b;
        this.b = zw1Var;
        this.c = str;
        this.d = lx0Var;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lx0 lx0Var = this.d;
        String str = this.c;
        zw1 zw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        zw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zw1Var.getMessagesController().m(str, false);
                    }
                    lx0Var.run();
                    zw1Var.getParentActivity();
                    l21.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zw1Var.getMessagesController().m(str, true);
                    }
                    lx0Var.run();
                    l21.o(zw1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
