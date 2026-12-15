// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n18 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ rv7 b;
    public final /* synthetic */ nv7[] c;

    public /* synthetic */ n18(rv7 rv7Var, nv7[] nv7VarArr) {
        this.b = rv7Var;
        this.c = nv7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nv7[] nv7VarArr = this.c;
        rv7 rv7Var = this.b;
        switch (b) {
            case 0:
                nv7 nv7Var = nv7VarArr[0];
                if (nv7Var != null) {
                    rv7Var.n(nv7Var, 1);
                    nv7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(rv7Var, nv7VarArr);
                break;
        }
    }

    public /* synthetic */ n18(nv7[] nv7VarArr, rv7 rv7Var) {
        this.c = nv7VarArr;
        this.b = rv7Var;
    }
}
