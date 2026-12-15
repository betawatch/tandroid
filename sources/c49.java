// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c49 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ f49 b;

    public c49(f49 f49Var, String str) {
        this.b = f49Var;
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
        f49 f49Var = this.b;
        long j = f49Var.h;
        long j2 = f49Var.f;
        String str = this.a;
        if (i == -1) {
            if (!f49Var.n && f49Var.r) {
                i8 = ((e) f49Var).currentAccount;
                mj7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) f49Var).currentAccount;
            SharedPreferences sharedPreferences = mj7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) f49Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) mj7.s1(i3).T.f(j2);
            if (f49Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) f49Var).currentAccount;
                    am7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) f49Var).currentAccount;
                    qx7.n(i4).N(j2);
                    i5 = ((e) f49Var).currentAccount;
                    am7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) f49Var).currentAccount;
            qx7.n(i6).c0(f49Var.f, f49Var.h, true);
            if (f49Var.s != null) {
                dy7 dy7Var = new dy7();
                dy7Var.d = j2;
                dy7Var.b = true;
                int g = e37.g("notify2_", str, sharedPreferences, 0);
                dy7Var.c = g;
                if (g != 0) {
                    dy7Var.a = e37.g("notifyuntil_", str, sharedPreferences, 0);
                }
                f49Var.s.b(dy7Var);
            }
        }
        f49Var.finishFragment();
    }
}
