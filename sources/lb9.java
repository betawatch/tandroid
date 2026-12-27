// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lb9 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ob9 b;

    public lb9(ob9 ob9Var, String str) {
        this.b = ob9Var;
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
        ob9 ob9Var = this.b;
        long j = ob9Var.h;
        long j2 = ob9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!ob9Var.n && ob9Var.r) {
                i8 = ((e) ob9Var).currentAccount;
                wp7.w1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) ob9Var).currentAccount;
            SharedPreferences sharedPreferences = wp7.w1(i2).c4;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) ob9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) wp7.w1(i3).W.f(j2);
            if (ob9Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) ob9Var).currentAccount;
                    ms7.b0(i7).K1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) ob9Var).currentAccount;
                    o48.n(i4).N(j2);
                    i5 = ((e) ob9Var).currentAccount;
                    ms7.b0(i5).K1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) ob9Var).currentAccount;
            o48.n(i6).c0(ob9Var.f, ob9Var.h, true);
            if (ob9Var.s != null) {
                c58 c58Var = new c58();
                c58Var.d = j2;
                c58Var.b = true;
                int g = cz6.g("notify2_", str, sharedPreferences, 0);
                c58Var.c = g;
                if (g != 0) {
                    c58Var.a = cz6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                ob9Var.s.i(c58Var);
            }
        }
        ob9Var.finishFragment();
    }
}
