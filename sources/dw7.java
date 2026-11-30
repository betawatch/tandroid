// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ lq7 b;
    public final /* synthetic */ hq7[] c;

    public /* synthetic */ dw7(lq7 lq7Var, hq7[] hq7VarArr) {
        this.b = lq7Var;
        this.c = hq7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hq7[] hq7VarArr = this.c;
        lq7 lq7Var = this.b;
        switch (b) {
            case 0:
                hq7 hq7Var = hq7VarArr[0];
                if (hq7Var != null) {
                    lq7Var.n(hq7Var, 1);
                    hq7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(lq7Var, hq7VarArr);
                break;
        }
    }

    public /* synthetic */ dw7(hq7[] hq7VarArr, lq7 lq7Var) {
        this.c = hq7VarArr;
        this.b = lq7Var;
    }
}
