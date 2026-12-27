// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq1 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ fy0 d;

    public /* synthetic */ iq1(byte b, fy0 fy0Var, rx1 rx1Var, String str) {
        this.a = b;
        this.b = rx1Var;
        this.c = str;
        this.d = fy0Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        fy0 fy0Var = this.d;
        String str = this.c;
        rx1 rx1Var = this.b;
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        rx1Var.getClass();
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        rx1Var.getMessagesController().m(str, false);
                    }
                    fy0Var.run();
                    rx1Var.getParentActivity();
                    g31.p(str);
                    break;
                }
                break;
            default:
                if (bool.booleanValue()) {
                    if (bool2.booleanValue()) {
                        rx1Var.getMessagesController().m(str, true);
                    }
                    fy0Var.run();
                    g31.o(rx1Var.getParentActivity(), str, false, null);
                    break;
                }
                break;
        }
    }
}
