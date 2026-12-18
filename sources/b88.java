// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b88 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ v18 b;
    public final /* synthetic */ r18[] c;

    public /* synthetic */ b88(v18 v18Var, r18[] r18VarArr) {
        this.b = v18Var;
        this.c = r18VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r18[] r18VarArr = this.c;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                r18 r18Var = r18VarArr[0];
                if (r18Var != null) {
                    v18Var.n(r18Var, 1);
                    r18VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(v18Var, r18VarArr);
                break;
        }
    }

    public /* synthetic */ b88(r18[] r18VarArr, v18 v18Var) {
        this.c = r18VarArr;
        this.b = v18Var;
    }
}
