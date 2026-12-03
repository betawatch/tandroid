// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px0 b;

    public /* synthetic */ nx0(px0 px0Var, byte b) {
        this.a = b;
        this.b = px0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px0 px0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                ux0 ux0Var = px0Var.d;
                toggleuseremojistatuspermission.bot = zg7.s1(ux0Var.I).o1(ux0Var.J);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(ux0Var.I).sendRequest(toggleuseremojistatuspermission, new ox0(px0Var, (byte) 1));
                break;
            case 1:
                ux0 ux0Var2 = px0Var.d;
                qr0.d(ux0Var2.getContext(), ux0Var2.I, ux0Var2.J).k(false, null);
                break;
            default:
                ux0 ux0Var3 = px0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    ro5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.Q2(ux0Var3.J));
                    ol.g3(parentLayout, "botPermissionLocation");
                    ux0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
