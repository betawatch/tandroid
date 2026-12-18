// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju1 b;

    public /* synthetic */ iu1(ju1 ju1Var, byte b) {
        this.a = b;
        this.b = ju1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju1 ju1Var = this.b;
        switch (b) {
            case 0:
                ot1 ot1Var = ju1Var.L.d0;
                if (ot1Var != null) {
                    ot1Var.q1();
                    break;
                }
                break;
            default:
                ot1 ot1Var2 = ju1Var.L.d0;
                if (ot1Var2 != null) {
                    ot1Var2.X0 = false;
                    s02 s02Var = ot1Var2.Y0;
                    if (s02Var != null) {
                        s02Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
