// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ p7b(dz0[] dz0VarArr, long j, byte b) {
        this.a = b;
        this.b = dz0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        dz0[] dz0VarArr = this.b;
        switch (b) {
            case 0:
                dz0VarArr[0].dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yv1.ra(j));
                    break;
                }
                break;
            case 1:
                dz0VarArr[0].dismiss();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new dc(j));
                    break;
                }
                break;
            case 2:
                dz0VarArr[0].dismiss();
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 3:
                dz0VarArr[0].dismiss();
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 4:
                dz0VarArr[0].dismiss();
                e T5 = LaunchActivity.T();
                if (T5 != null) {
                    T5.presentFragment(ProfileActivity.m3(j));
                    break;
                }
                break;
            case 5:
                dz0VarArr[0].dismiss();
                e T6 = LaunchActivity.T();
                if (T6 != null) {
                    T6.presentFragment(yv1.ra(j));
                    break;
                }
                break;
            default:
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                }
                e T7 = LaunchActivity.T();
                if (T7 != null) {
                    T7.presentFragment(yv1.ra(j));
                    break;
                }
                break;
        }
    }
}
