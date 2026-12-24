// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq1 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ky0 d;

    public /* synthetic */ oq1(byte b, ky0 ky0Var, yx1 yx1Var, String str) {
        this.a = b;
        this.b = yx1Var;
        this.c = str;
        this.d = ky0Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ky0 ky0Var = this.d;
        String str = this.c;
        yx1 yx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        yx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yx1Var.getMessagesController().m(str, false);
                    }
                    ky0Var.run();
                    yx1Var.getParentActivity();
                    m31.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        yx1Var.getMessagesController().m(str, true);
                    }
                    ky0Var.run();
                    m31.o(yx1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
