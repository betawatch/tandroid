// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
