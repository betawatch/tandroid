// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pb9 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ sb9 b;

    public pb9(sb9 sb9Var, String str) {
        this.b = sb9Var;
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
        sb9 sb9Var = this.b;
        long j = sb9Var.h;
        long j2 = sb9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!sb9Var.n && sb9Var.r) {
                i8 = ((e) sb9Var).currentAccount;
                cq7.w1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) sb9Var).currentAccount;
            SharedPreferences sharedPreferences = cq7.w1(i2).c4;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) sb9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) cq7.w1(i3).W.f(j2);
            if (sb9Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) sb9Var).currentAccount;
                    qs7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) sb9Var).currentAccount;
                    t48.n(i4).N(j2);
                    i5 = ((e) sb9Var).currentAccount;
                    qs7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) sb9Var).currentAccount;
            t48.n(i6).c0(sb9Var.f, sb9Var.h, true);
            if (sb9Var.s != null) {
                h58 h58Var = new h58();
                h58Var.d = j2;
                h58Var.b = true;
                int g = jz6.g("notify2_", str, sharedPreferences, 0);
                h58Var.c = g;
                if (g != 0) {
                    h58Var.a = jz6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                sb9Var.s.h(h58Var);
            }
        }
        sb9Var.finishFragment();
    }
}
