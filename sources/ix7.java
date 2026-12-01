// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ or7 b;
    public final /* synthetic */ kr7[] c;

    public /* synthetic */ ix7(or7 or7Var, kr7[] kr7VarArr) {
        this.b = or7Var;
        this.c = kr7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kr7[] kr7VarArr = this.c;
        or7 or7Var = this.b;
        switch (b) {
            case 0:
                kr7 kr7Var = kr7VarArr[0];
                if (kr7Var != null) {
                    or7Var.n(kr7Var, 1);
                    kr7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(or7Var, kr7VarArr);
                break;
        }
    }

    public /* synthetic */ ix7(kr7[] kr7VarArr, or7 or7Var) {
        this.c = kr7VarArr;
        this.b = or7Var;
    }
}
