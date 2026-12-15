// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o18 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sv7 b;
    public final /* synthetic */ ov7[] c;

    public /* synthetic */ o18(sv7 sv7Var, ov7[] ov7VarArr) {
        this.b = sv7Var;
        this.c = ov7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ov7[] ov7VarArr = this.c;
        sv7 sv7Var = this.b;
        switch (b) {
            case 0:
                ov7 ov7Var = ov7VarArr[0];
                if (ov7Var != null) {
                    sv7Var.n(ov7Var, 1);
                    ov7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(sv7Var, ov7VarArr);
                break;
        }
    }

    public /* synthetic */ o18(ov7[] ov7VarArr, sv7 sv7Var) {
        this.c = ov7VarArr;
        this.b = sv7Var;
    }
}
