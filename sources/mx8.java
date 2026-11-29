// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mx8 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ px8 b;

    public mx8(px8 px8Var, String str) {
        this.b = px8Var;
        this.a = str;
    }

    @Override // d6
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        px8 px8Var = this.b;
        long j = px8Var.h;
        long j2 = px8Var.f;
        String str = this.a;
        if (i == -1) {
            if (!px8Var.n && px8Var.r) {
                i8 = ((e) px8Var).currentAccount;
                ye7.t1(i8).X3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) px8Var).currentAccount;
            SharedPreferences sharedPreferences = ye7.t1(i2).X3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) px8Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) ye7.t1(i3).R.f(j2);
            if (px8Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) px8Var).currentAccount;
                    nh7.a0(i7).G1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) px8Var).currentAccount;
                    nr7.n(i4).N(j2);
                    i5 = ((e) px8Var).currentAccount;
                    nh7.a0(i5).G1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) px8Var).currentAccount;
            nr7.n(i6).c0(px8Var.f, px8Var.h, true);
            if (px8Var.s != null) {
                bs7 bs7Var = new bs7();
                bs7Var.d = j2;
                bs7Var.b = true;
                int g = ow6.g("notify2_", str, sharedPreferences, 0);
                bs7Var.c = g;
                if (g != 0) {
                    bs7Var.a = ow6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                px8Var.s.e(bs7Var);
            }
        }
        px8Var.finishFragment();
    }
}
