// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k18 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ov7 b;
    public final /* synthetic */ kv7[] c;

    public /* synthetic */ k18(ov7 ov7Var, kv7[] kv7VarArr) {
        this.b = ov7Var;
        this.c = kv7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kv7[] kv7VarArr = this.c;
        ov7 ov7Var = this.b;
        switch (b) {
            case 0:
                kv7 kv7Var = kv7VarArr[0];
                if (kv7Var != null) {
                    ov7Var.n(kv7Var, 1);
                    kv7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(ov7Var, kv7VarArr);
                break;
        }
    }

    public /* synthetic */ k18(kv7[] kv7VarArr, ov7 ov7Var) {
        this.c = kv7VarArr;
        this.b = ov7Var;
    }
}
