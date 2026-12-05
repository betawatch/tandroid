// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class k40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aj2 b;
    public final /* synthetic */ tj5 c;

    public /* synthetic */ k40(aj2 aj2Var, tj5 tj5Var, byte b) {
        this.a = b;
        this.b = aj2Var;
        this.c = tj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj5 tj5Var = this.c;
        aj2 aj2Var = this.b;
        switch (b) {
            case 0:
                m40 m40Var = (m40) aj2Var.c;
                String str = wjc.a;
                dc3 dc3Var = ((o84) m40Var).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1032, new cc3(U, tj5Var, (byte) 7));
                break;
            default:
                m40 m40Var2 = (m40) aj2Var.c;
                String str2 = wjc.a;
                dc3 dc3Var2 = ((o84) m40Var2).a.s;
                ck U2 = dc3Var2.U();
                dc3Var2.V(U2, 1031, new zb3(U2, tj5Var, (byte) 20));
                break;
        }
    }
}
