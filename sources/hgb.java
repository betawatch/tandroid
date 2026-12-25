// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ hgb(h01[] h01VarArr, long j, byte b) {
        this.a = b;
        this.b = h01VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        h01[] h01VarArr = this.b;
        switch (b) {
            case 0:
                h01VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(wx1.oa(j));
                    break;
                }
                break;
            case 1:
                h01VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    break;
                }
                break;
            case 2:
                h01VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                h01VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 4:
                h01VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 5:
                h01VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(wx1.oa(j));
                    break;
                }
                break;
            default:
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(wx1.oa(j));
                    break;
                }
                break;
        }
    }
}
