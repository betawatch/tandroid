// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class h40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ h40(aj2 aj2Var, Exception exc, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                m40 m40Var = (m40) aj2Var.c;
                String str = wjc.a;
                dc3 dc3Var = ((o84) m40Var).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1029, new zb3(U, exc, (byte) 5));
                break;
            default:
                m40 m40Var2 = (m40) aj2Var.c;
                String str2 = wjc.a;
                dc3 dc3Var2 = ((o84) m40Var2).a.s;
                ck U2 = dc3Var2.U();
                dc3Var2.V(U2, 1014, new zb3(U2, exc, (byte) 27));
                break;
        }
    }
}
