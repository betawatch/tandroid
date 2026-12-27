// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq1 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fy0 d;

    public /* synthetic */ hq1(byte b, fy0 fy0Var, qx1 qx1Var, String str) {
        this.a = b;
        this.b = qx1Var;
        this.c = str;
        this.d = fy0Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fy0 fy0Var = this.d;
        String str = this.c;
        qx1 qx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        qx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        qx1Var.getMessagesController().m(str, false);
                    }
                    fy0Var.run();
                    qx1Var.getParentActivity();
                    f31.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        qx1Var.getMessagesController().m(str, true);
                    }
                    fy0Var.run();
                    f31.o(qx1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
