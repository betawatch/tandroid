// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ tw0 d;

    public /* synthetic */ so1(byte b, tw0 tw0Var, zv1 zv1Var, String str) {
        this.a = b;
        this.b = zv1Var;
        this.c = str;
        this.d = tw0Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        tw0 tw0Var = this.d;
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
                    tw0Var.run();
                    s11.o(zv1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        zv1Var.getMessagesController().m(str, false);
                    }
                    tw0Var.run();
                    zv1Var.getParentActivity();
                    s11.p(str);
                    break;
                }
                break;
        }
    }
}
