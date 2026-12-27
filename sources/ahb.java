// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ahb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ ahb(d01[] d01VarArr, long j, byte b) {
        this.a = b;
        this.b = d01VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        d01[] d01VarArr = this.b;
        switch (b) {
            case 0:
                d01VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(rx1.ra(j));
                    break;
                }
                break;
            case 1:
                d01VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new fc(j));
                    break;
                }
                break;
            case 2:
                d01VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                d01VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 4:
                d01VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 5:
                d01VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(rx1.ra(j));
                    break;
                }
                break;
            default:
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(rx1.ra(j));
                    break;
                }
                break;
        }
    }
}
