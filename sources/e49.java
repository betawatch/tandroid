// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class e49 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ h49 b;

    public e49(h49 h49Var, String str) {
        this.b = h49Var;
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
        h49 h49Var = this.b;
        long j = h49Var.h;
        long j2 = h49Var.f;
        String str = this.a;
        if (i == -1) {
            if (!h49Var.n && h49Var.r) {
                i8 = ((e) h49Var).currentAccount;
                oj7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) h49Var).currentAccount;
            SharedPreferences sharedPreferences = oj7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) h49Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) oj7.s1(i3).T.f(j2);
            if (h49Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) h49Var).currentAccount;
                    cm7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) h49Var).currentAccount;
                    sx7.n(i4).N(j2);
                    i5 = ((e) h49Var).currentAccount;
                    cm7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) h49Var).currentAccount;
            sx7.n(i6).c0(h49Var.f, h49Var.h, true);
            if (h49Var.s != null) {
                fy7 fy7Var = new fy7();
                fy7Var.d = j2;
                fy7Var.b = true;
                int g = g37.g("notify2_", str, sharedPreferences, 0);
                fy7Var.c = g;
                if (g != 0) {
                    fy7Var.a = g37.g("notifyuntil_", str, sharedPreferences, 0);
                }
                h49Var.s.b(fy7Var);
            }
        }
        h49Var.finishFragment();
    }
}
