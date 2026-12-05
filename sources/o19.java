// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o19 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r19 b;

    public o19(r19 r19Var, String str) {
        this.b = r19Var;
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
        r19 r19Var = this.b;
        long j = r19Var.h;
        long j2 = r19Var.f;
        String str = this.a;
        if (i == -1) {
            if (!r19Var.n && r19Var.r) {
                i8 = ((e) r19Var).currentAccount;
                kh7.s1(i8).Z3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) r19Var).currentAccount;
            SharedPreferences sharedPreferences = kh7.s1(i2).Z3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) r19Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) kh7.s1(i3).T.f(j2);
            if (r19Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) r19Var).currentAccount;
                    ak7.a0(i7).H1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) r19Var).currentAccount;
                    qv7.n(i4).N(j2);
                    i5 = ((e) r19Var).currentAccount;
                    ak7.a0(i5).H1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) r19Var).currentAccount;
            qv7.n(i6).c0(r19Var.f, r19Var.h, true);
            if (r19Var.s != null) {
                dw7 dw7Var = new dw7();
                dw7Var.d = j2;
                dw7Var.b = true;
                int g = wx6.g("notify2_", str, sharedPreferences, 0);
                dw7Var.c = g;
                if (g != 0) {
                    dw7Var.a = wx6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                r19Var.s.b(dw7Var);
            }
        }
        r19Var.finishFragment();
    }
}
