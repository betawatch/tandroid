// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx0 b;

    public /* synthetic */ bx0(dx0 dx0Var, byte b) {
        this.a = b;
        this.b = dx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dx0 dx0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                ix0 ix0Var = dx0Var.d;
                toggleuseremojistatuspermission.bot = fg7.s1(ix0Var.I).o1(ix0Var.J);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(ix0Var.I).sendRequest(toggleuseremojistatuspermission, new cx0(dx0Var, (byte) 1));
                break;
            case 1:
                ix0 ix0Var2 = dx0Var.d;
                er0.d(ix0Var2.getContext(), ix0Var2.I, ix0Var2.J).k(false, null);
                break;
            default:
                ix0 ix0Var3 = dx0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    wn5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.Q2(ix0Var3.J));
                    gl.g3(parentLayout, "botPermissionLocation");
                    ix0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
