// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ sv0 d;

    public /* synthetic */ po1(byte b, sv0 sv0Var, cw1 cw1Var, String str) {
        this.a = b;
        this.b = cw1Var;
        this.c = str;
        this.d = sv0Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        sv0 sv0Var = this.d;
        String str = this.c;
        cw1 cw1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        cw1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        cw1Var.getMessagesController().m(str, true);
                    }
                    sv0Var.run();
                    l11.o(cw1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        cw1Var.getMessagesController().m(str, false);
                    }
                    sv0Var.run();
                    cw1Var.getParentActivity();
                    l11.p(str);
                    break;
                }
                break;
        }
    }
}
