// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iy0 b;

    public /* synthetic */ gy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                ssd ssdVar = new ssd();
                ny0 ny0Var = iy0Var.d;
                ssdVar.bot = mk7.w1(ny0Var.L).s1(ny0Var.M);
                ssdVar.enabled = false;
                ConnectionsManager.getInstance(ny0Var.L).sendRequest(ssdVar, new hy0(iy0Var, (byte) 1));
                break;
            case 1:
                ny0 ny0Var2 = iy0Var.d;
                ps0.d(ny0Var2.getContext(), ny0Var2.L, ny0Var2.M).k(false, null);
                break;
            default:
                ny0 ny0Var3 = iy0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    lr5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(ny0Var3.M));
                    nm.k3(parentLayout, "botPermissionLocation");
                    ny0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
