// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ q2b(yx0[] yx0VarArr, long j, byte b) {
        this.a = b;
        this.b = yx0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yx0[] yx0VarArr = this.b;
        switch (b) {
            case 0:
                yx0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ov1.fa(j));
                    break;
                }
                break;
            case 1:
                yx0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new bc(j));
                    break;
                }
                break;
            case 2:
                yx0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.P2(j));
                    break;
                }
                break;
            case 3:
                yx0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.P2(j));
                    break;
                }
                break;
            case 4:
                yx0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.P2(j));
                    break;
                }
                break;
            case 5:
                yx0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(ov1.fa(j));
                    break;
                }
                break;
            default:
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(ov1.fa(j));
                    break;
                }
                break;
        }
    }
}
