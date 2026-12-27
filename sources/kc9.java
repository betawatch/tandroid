// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kc9 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ nc9 b;

    public kc9(nc9 nc9Var, String str) {
        this.b = nc9Var;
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
        nc9 nc9Var = this.b;
        long j = nc9Var.h;
        long j2 = nc9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!nc9Var.n && nc9Var.r) {
                i8 = ((e) nc9Var).currentAccount;
                kq7.w1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) nc9Var).currentAccount;
            SharedPreferences sharedPreferences = kq7.w1(i2).c4;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) nc9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) kq7.w1(i3).W.f(j2);
            if (nc9Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) nc9Var).currentAccount;
                    at7.b0(i7).K1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) nc9Var).currentAccount;
                    c58.n(i4).N(j2);
                    i5 = ((e) nc9Var).currentAccount;
                    at7.b0(i5).K1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) nc9Var).currentAccount;
            c58.n(i6).c0(nc9Var.f, nc9Var.h, true);
            if (nc9Var.s != null) {
                q58 q58Var = new q58();
                q58Var.d = j2;
                q58Var.b = true;
                int g = qz6.g("notify2_", str, sharedPreferences, 0);
                q58Var.c = g;
                if (g != 0) {
                    q58Var.a = qz6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                nc9Var.s.i(q58Var);
            }
        }
        nc9Var.finishFragment();
    }
}
