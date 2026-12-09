// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g39 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ k39 b;

    public g39(k39 k39Var, String str) {
        this.b = k39Var;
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
        k39 k39Var = this.b;
        long j = k39Var.h;
        long j2 = k39Var.f;
        String str = this.a;
        if (i == -1) {
            if (!k39Var.n && k39Var.r) {
                i8 = ((e) k39Var).currentAccount;
                xi7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) k39Var).currentAccount;
            SharedPreferences sharedPreferences = xi7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) k39Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) xi7.s1(i3).T.f(j2);
            if (k39Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) k39Var).currentAccount;
                    ml7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) k39Var).currentAccount;
                    cx7.n(i4).N(j2);
                    i5 = ((e) k39Var).currentAccount;
                    ml7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) k39Var).currentAccount;
            cx7.n(i6).c0(k39Var.f, k39Var.h, true);
            if (k39Var.s != null) {
                px7 px7Var = new px7();
                px7Var.d = j2;
                px7Var.b = true;
                int g = j07.g("notify2_", str, sharedPreferences, 0);
                px7Var.c = g;
                if (g != 0) {
                    px7Var.a = j07.g("notifyuntil_", str, sharedPreferences, 0);
                }
                k39Var.s.f(px7Var);
            }
        }
        k39Var.finishFragment();
    }
}
