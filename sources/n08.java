// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n08 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ru7 b;
    public final /* synthetic */ nu7[] c;

    public /* synthetic */ n08(ru7 ru7Var, nu7[] nu7VarArr) {
        this.b = ru7Var;
        this.c = nu7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nu7[] nu7VarArr = this.c;
        ru7 ru7Var = this.b;
        switch (b) {
            case 0:
                nu7 nu7Var = nu7VarArr[0];
                if (nu7Var != null) {
                    ru7Var.n(nu7Var, 1);
                    nu7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(ru7Var, nu7VarArr);
                break;
        }
    }

    public /* synthetic */ n08(nu7[] nu7VarArr, ru7 ru7Var) {
        this.c = nu7VarArr;
        this.b = ru7Var;
    }
}
