// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oz7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yt7 b;
    public final /* synthetic */ ut7[] c;

    public /* synthetic */ oz7(yt7 yt7Var, ut7[] ut7VarArr) {
        this.b = yt7Var;
        this.c = ut7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ut7[] ut7VarArr = this.c;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
                ut7 ut7Var = ut7VarArr[0];
                if (ut7Var != null) {
                    yt7Var.n(ut7Var, 1);
                    ut7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(yt7Var, ut7VarArr);
                break;
        }
    }

    public /* synthetic */ oz7(ut7[] ut7VarArr, yt7 yt7Var) {
        this.c = ut7VarArr;
        this.b = yt7Var;
    }
}
