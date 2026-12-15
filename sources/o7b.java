// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ o7b(vy0[] vy0VarArr, long j, byte b) {
        this.a = b;
        this.b = vy0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        vy0[] vy0VarArr = this.b;
        switch (b) {
            case 0:
                vy0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(gw1.da(j));
                    break;
                }
                break;
            case 1:
                vy0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new fc(j));
                    break;
                }
                break;
            case 2:
                vy0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 3:
                vy0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 4:
                vy0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.b3(j));
                    break;
                }
                break;
            case 5:
                vy0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(gw1.da(j));
                    break;
                }
                break;
            default:
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(gw1.da(j));
                    break;
                }
                break;
        }
    }
}
