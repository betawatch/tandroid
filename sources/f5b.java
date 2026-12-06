// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0[] b;
    public final /* synthetic */ long c;

    public /* synthetic */ f5b(qy0[] qy0VarArr, long j, byte b) {
        this.a = b;
        this.b = qy0VarArr;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        qy0[] qy0VarArr = this.b;
        switch (b) {
            case 0:
                qy0VarArr[0].dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(gw1.ga(j));
                    break;
                }
                break;
            case 1:
                qy0VarArr[0].dismiss();
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new ec(j));
                    break;
                }
                break;
            case 2:
                qy0VarArr[0].dismiss();
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(ProfileActivity.a3(j));
                    break;
                }
                break;
            case 3:
                qy0VarArr[0].dismiss();
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    S4.presentFragment(ProfileActivity.a3(j));
                    break;
                }
                break;
            case 4:
                qy0VarArr[0].dismiss();
                e S5 = LaunchActivity.S();
                if (S5 != null) {
                    S5.presentFragment(ProfileActivity.a3(j));
                    break;
                }
                break;
            case 5:
                qy0VarArr[0].dismiss();
                e S6 = LaunchActivity.S();
                if (S6 != null) {
                    S6.presentFragment(gw1.ga(j));
                    break;
                }
                break;
            default:
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                }
                e S7 = LaunchActivity.S();
                if (S7 != null) {
                    S7.presentFragment(gw1.ga(j));
                    break;
                }
                break;
        }
    }
}
