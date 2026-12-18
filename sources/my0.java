// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy0 b;

    public /* synthetic */ my0(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                ty0 ty0Var = oy0Var.d;
                toggleuseremojistatuspermission.bot = ep7.s1(ty0Var.L).o1(ty0Var.M);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(ty0Var.L).sendRequest(toggleuseremojistatuspermission, new ny0(oy0Var, (byte) 1));
                break;
            case 1:
                ty0 ty0Var2 = oy0Var.d;
                ss0.d(ty0Var2.getContext(), ty0Var2.L, ty0Var2.M).k(false, null);
                break;
            default:
                ty0 ty0Var3 = oy0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    aw5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.i3(ty0Var3.M));
                    cm.i3(parentLayout, "botPermissionLocation");
                    ty0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
