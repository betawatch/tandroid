// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ lz0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                sz0 sz0Var = nz0Var.d;
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = pq7.v1(sz0Var.L).r1(sz0Var.M);
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = false;
                ConnectionsManager.getInstance(sz0Var.L).sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new mz0(nz0Var, (byte) 1));
                break;
            case 1:
                sz0 sz0Var2 = nz0Var.d;
                st0.d(sz0Var2.getContext(), sz0Var2.L, sz0Var2.M).k(false, null);
                break;
            default:
                sz0 sz0Var3 = nz0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    hx5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(sz0Var3.M));
                    cn.j3(parentLayout, "botPermissionLocation");
                    sz0Var3.m(true);
                    break;
                }
                break;
        }
    }
}
