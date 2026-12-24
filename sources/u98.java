// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u98 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ j38 b;
    public final /* synthetic */ f38[] c;

    public /* synthetic */ u98(j38 j38Var, f38[] f38VarArr) {
        this.b = j38Var;
        this.c = f38VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f38[] f38VarArr = this.c;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                f38 f38Var = f38VarArr[0];
                if (f38Var != null) {
                    j38Var.n(f38Var, 1);
                    f38VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(j38Var, f38VarArr);
                break;
        }
    }

    public /* synthetic */ u98(f38[] f38VarArr, j38 j38Var) {
        this.c = f38VarArr;
        this.b = j38Var;
    }
}
