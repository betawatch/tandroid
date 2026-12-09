// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip1 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ cw0 d;

    public /* synthetic */ ip1(byte b, cw0 cw0Var, kw1 kw1Var, String str) {
        this.a = b;
        this.b = kw1Var;
        this.c = str;
        this.d = cw0Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cw0 cw0Var = this.d;
        String str = this.c;
        kw1 kw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        kw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        kw1Var.getMessagesController().m(str, true);
                    }
                    cw0Var.run();
                    v11.o(kw1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        kw1Var.getMessagesController().m(str, false);
                    }
                    cw0Var.run();
                    kw1Var.getParentActivity();
                    v11.p(str);
                    break;
                }
                break;
        }
    }
}
