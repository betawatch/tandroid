// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v29 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ z29 b;

    public v29(z29 z29Var, String str) {
        this.b = z29Var;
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
        z29 z29Var = this.b;
        long j = z29Var.h;
        long j2 = z29Var.f;
        String str = this.a;
        if (i == -1) {
            if (!z29Var.n && z29Var.r) {
                i8 = ((e) z29Var).currentAccount;
                li7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) z29Var).currentAccount;
            SharedPreferences sharedPreferences = li7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) z29Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) li7.s1(i3).T.f(j2);
            if (z29Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) z29Var).currentAccount;
                    zk7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) z29Var).currentAccount;
                    pw7.n(i4).N(j2);
                    i5 = ((e) z29Var).currentAccount;
                    zk7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) z29Var).currentAccount;
            pw7.n(i6).c0(z29Var.f, z29Var.h, true);
            if (z29Var.s != null) {
                cx7 cx7Var = new cx7();
                cx7Var.d = j2;
                cx7Var.b = true;
                int g = xz6.g("notify2_", str, sharedPreferences, 0);
                cx7Var.c = g;
                if (g != 0) {
                    cx7Var.a = xz6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                z29Var.s.b(cx7Var);
            }
        }
        z29Var.finishFragment();
    }
}
