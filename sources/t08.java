// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t08 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ dv7 b;
    public final /* synthetic */ zu7[] c;

    public /* synthetic */ t08(dv7 dv7Var, zu7[] zu7VarArr) {
        this.b = dv7Var;
        this.c = zu7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu7[] zu7VarArr = this.c;
        dv7 dv7Var = this.b;
        switch (b) {
            case 0:
                zu7 zu7Var = zu7VarArr[0];
                if (zu7Var != null) {
                    dv7Var.n(zu7Var, 1);
                    zu7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(dv7Var, zu7VarArr);
                break;
        }
    }

    public /* synthetic */ t08(zu7[] zu7VarArr, dv7 dv7Var) {
        this.c = zu7VarArr;
        this.b = dv7Var;
    }
}
