// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ k3b(ly0[] ly0VarArr, long j, byte b) {
        this.a = b;
        this.b = ly0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ly0[] ly0VarArr = this.b;
        switch (b) {
            case 0:
                ly0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(cw1.ga(j));
                    break;
                }
                break;
            case 1:
                ly0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new cc(j));
                    break;
                }
                break;
            case 2:
                ly0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 3:
                ly0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 4:
                ly0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 5:
                ly0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(cw1.ga(j));
                    break;
                }
                break;
            default:
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(cw1.ga(j));
                    break;
                }
                break;
        }
    }
}
