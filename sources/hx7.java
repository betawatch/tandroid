// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hx7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nr7 b;
    public final /* synthetic */ jr7[] c;

    public /* synthetic */ hx7(nr7 nr7Var, jr7[] jr7VarArr) {
        this.b = nr7Var;
        this.c = jr7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jr7[] jr7VarArr = this.c;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                jr7 jr7Var = jr7VarArr[0];
                if (jr7Var != null) {
                    nr7Var.n(jr7Var, 1);
                    jr7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(nr7Var, jr7VarArr);
                break;
        }
    }

    public /* synthetic */ hx7(jr7[] jr7VarArr, nr7 nr7Var) {
        this.c = jr7VarArr;
        this.b = nr7Var;
    }
}
