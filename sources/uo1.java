// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ kw0 d;

    public /* synthetic */ uo1(byte b, kw0 kw0Var, yv1 yv1Var, String str) {
        this.a = b;
        this.b = yv1Var;
        this.c = str;
        this.d = kw0Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kw0 kw0Var = this.d;
        String str = this.c;
        yv1 yv1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        yv1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, false);
                    }
                    kw0Var.run();
                    yv1Var.getParentActivity();
                    f21.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yv1Var.getMessagesController().m(str, true);
                    }
                    kw0Var.run();
                    f21.o(yv1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
