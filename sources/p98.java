// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p98 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e38 b;
    public final /* synthetic */ a38[] c;

    public /* synthetic */ p98(e38 e38Var, a38[] a38VarArr) {
        this.b = e38Var;
        this.c = a38VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a38[] a38VarArr = this.c;
        e38 e38Var = this.b;
        switch (b) {
            case 0:
                a38 a38Var = a38VarArr[0];
                if (a38Var != null) {
                    e38Var.n(a38Var, 1);
                    a38VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(e38Var, a38VarArr);
                break;
        }
    }

    public /* synthetic */ p98(a38[] a38VarArr, e38 e38Var) {
        this.c = a38VarArr;
        this.b = e38Var;
    }
}
