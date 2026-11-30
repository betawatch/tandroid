// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn1 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ tu0 d;

    public /* synthetic */ jn1(byte b, tu0 tu0Var, cv1 cv1Var, String str) {
        this.a = b;
        this.b = cv1Var;
        this.c = str;
        this.d = tu0Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tu0 tu0Var = this.d;
        String str = this.c;
        cv1 cv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        cv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        cv1Var.getMessagesController().m(str, true);
                    }
                    tu0Var.run();
                    n01.o(cv1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        cv1Var.getMessagesController().m(str, false);
                    }
                    tu0Var.run();
                    cv1Var.getParentActivity();
                    n01.p(str);
                    break;
                }
                break;
        }
    }
}
