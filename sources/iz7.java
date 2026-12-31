// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ws7 b;
    public final /* synthetic */ ss7[] c;

    public /* synthetic */ iz7(ws7 ws7Var, ss7[] ss7VarArr) {
        this.b = ws7Var;
        this.c = ss7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss7[] ss7VarArr = this.c;
        ws7 ws7Var = this.b;
        switch (b) {
            case 0:
                ss7 ss7Var = ss7VarArr[0];
                if (ss7Var != null) {
                    ws7Var.n(ss7Var, 1);
                    ss7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(ws7Var, ss7VarArr);
                break;
        }
    }

    public /* synthetic */ iz7(ss7[] ss7VarArr, ws7 ws7Var) {
        this.c = ss7VarArr;
        this.b = ws7Var;
    }
}
