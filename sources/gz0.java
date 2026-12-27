// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz0 b;

    public /* synthetic */ gz0(iz0 iz0Var, byte b) {
        this.a = b;
        this.b = iz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz0 iz0Var = this.b;
        switch (b) {
            case 0:
                uxc uxcVar = new uxc();
                nz0 nz0Var = iz0Var.d;
                uxcVar.bot = kq7.w1(nz0Var.L).s1(nz0Var.M);
                uxcVar.enabled = false;
                ConnectionsManager.getInstance(nz0Var.L).sendRequest(uxcVar, new hz0(iz0Var, (byte) 1));
                break;
            case 1:
                nz0 nz0Var2 = iz0Var.d;
                nt0.d(nz0Var2.getContext(), nz0Var2.L, nz0Var2.M).k(false, null);
                break;
            default:
                nz0 nz0Var3 = iz0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    yw5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(nz0Var3.M));
                    an.k3(parentLayout, "botPermissionLocation");
                    nz0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
