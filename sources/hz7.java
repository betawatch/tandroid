// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rt7 b;
    public final /* synthetic */ nt7[] c;

    public /* synthetic */ hz7(rt7 rt7Var, nt7[] nt7VarArr) {
        this.b = rt7Var;
        this.c = nt7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt7[] nt7VarArr = this.c;
        rt7 rt7Var = this.b;
        switch (b) {
            case 0:
                nt7 nt7Var = nt7VarArr[0];
                if (nt7Var != null) {
                    rt7Var.n(nt7Var, 1);
                    nt7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(rt7Var, nt7VarArr);
                break;
        }
    }

    public /* synthetic */ hz7(nt7[] nt7VarArr, rt7 rt7Var) {
        this.c = nt7VarArr;
        this.b = rt7Var;
    }
}
