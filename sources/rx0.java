// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mi4 b;

    public /* synthetic */ rx0(mi4 mi4Var, byte b) {
        this.a = b;
        this.b = mi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        mi4 mi4Var = this.b;
        switch (b) {
            case 0:
                z1e z1eVar = new z1e();
                xx0 xx0Var = (xx0) mi4Var.e;
                z1eVar.bot = rd7.w1(xx0Var.L).s1(xx0Var.M);
                z1eVar.enabled = false;
                ConnectionsManager.getInstance(xx0Var.L).sendRequest(z1eVar, new sx0(mi4Var, b2));
                break;
            case 1:
                xx0 xx0Var2 = (xx0) mi4Var.e;
                ds0.d(xx0Var2.getContext(), xx0Var2.L, xx0Var2.M).k(false, null);
                break;
            default:
                xx0 xx0Var3 = (xx0) mi4Var.e;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    hm5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(xx0Var3.M));
                    pm.k3(parentLayout, "botPermissionLocation");
                    xx0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
