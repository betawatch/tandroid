// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class k33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o33 b;
    public final /* synthetic */ s23 c;

    public /* synthetic */ k33(o33 o33Var, s23 s23Var, byte b) {
        this.a = b;
        this.b = o33Var;
        this.c = s23Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        o33 o33Var = this.b;
        switch (b) {
            case 0:
                f43 f43Var = o33Var.f;
                if (f43Var != null) {
                    f43Var.a(obj);
                    return;
                } else {
                    yv5.e("callback");
                    throw null;
                }
            default:
                f43 f43Var2 = o33Var.f;
                if (f43Var2 == null) {
                    yv5.e("callback");
                    throw null;
                }
                if (obj == null) {
                    obj = new r23("No provider data returned", (byte) 2);
                }
                f43Var2.a(obj);
                return;
        }
    }
}
