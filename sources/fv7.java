// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ op7 b;
    public final /* synthetic */ kp7[] c;

    public /* synthetic */ fv7(op7 op7Var, kp7[] kp7VarArr) {
        this.b = op7Var;
        this.c = kp7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kp7[] kp7VarArr = this.c;
        op7 op7Var = this.b;
        switch (b) {
            case 0:
                kp7 kp7Var = kp7VarArr[0];
                if (kp7Var != null) {
                    op7Var.n(kp7Var, 1);
                    kp7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(op7Var, kp7VarArr);
                break;
        }
    }

    public /* synthetic */ fv7(kp7[] kp7VarArr, op7 op7Var) {
        this.c = kp7VarArr;
        this.b = op7Var;
    }
}
