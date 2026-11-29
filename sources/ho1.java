// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho1 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ tv0 d;

    public /* synthetic */ ho1(byte b, tv0 tv0Var, zv1 zv1Var, String str) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
        this.d = tv0Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tv0 tv0Var = this.d;
        String str = this.c;
        zv1 zv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        zv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zv1Var.getMessagesController().m(str, true);
                    }
                    tv0Var.run();
                    m11.o(zv1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zv1Var.getMessagesController().m(str, false);
                    }
                    tv0Var.run();
                    zv1Var.getParentActivity();
                    m11.p(str);
                    break;
                }
                break;
        }
    }
}
