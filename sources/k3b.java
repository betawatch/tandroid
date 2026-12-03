// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ k3b(ky0[] ky0VarArr, long j, byte b) {
        this.a = b;
        this.b = ky0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ky0[] ky0VarArr = this.b;
        switch (b) {
            case 0:
                ky0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(bw1.ga(j));
                    break;
                }
                break;
            case 1:
                ky0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new cc(j));
                    break;
                }
                break;
            case 2:
                ky0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 3:
                ky0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 4:
                ky0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.Q2(j));
                    break;
                }
                break;
            case 5:
                ky0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(bw1.ga(j));
                    break;
                }
                break;
            default:
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(bw1.ga(j));
                    break;
                }
                break;
        }
    }
}
