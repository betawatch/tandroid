// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ly8 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ oy8 b;

    public ly8(oy8 oy8Var, String str) {
        this.b = oy8Var;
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
        oy8 oy8Var = this.b;
        long j = oy8Var.h;
        long j2 = oy8Var.f;
        String str = this.a;
        if (i == -1) {
            if (!oy8Var.n && oy8Var.r) {
                i8 = ((e) oy8Var).currentAccount;
                ef7.s1(i8).X3.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) oy8Var).currentAccount;
            SharedPreferences sharedPreferences = ef7.s1(i2).X3;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) oy8Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) ef7.s1(i3).R.f(j2);
            if (oy8Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) oy8Var).currentAccount;
                    uh7.a0(i7).G1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) oy8Var).currentAccount;
                    ls7.n(i4).N(j2);
                    i5 = ((e) oy8Var).currentAccount;
                    uh7.a0(i5).G1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) oy8Var).currentAccount;
            ls7.n(i6).c0(oy8Var.f, oy8Var.h, true);
            if (oy8Var.s != null) {
                ys7 ys7Var = new ys7();
                ys7Var.d = j2;
                ys7Var.b = true;
                int g = uv6.g("notify2_", str, sharedPreferences, 0);
                ys7Var.c = g;
                if (g != 0) {
                    ys7Var.a = uv6.g("notifyuntil_", str, sharedPreferences, 0);
                }
                oy8Var.s.e(ys7Var);
            }
        }
        oy8Var.finishFragment();
    }
}
