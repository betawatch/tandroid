// default package

import android.content.SharedPreferences;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oc9 extends d6 {
    public final /* synthetic */ String a;
    public final /* synthetic */ rc9 b;

    public oc9(rc9 rc9Var, String str) {
        this.b = rc9Var;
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
        rc9 rc9Var = this.b;
        long j = rc9Var.h;
        long j2 = rc9Var.f;
        String str = this.a;
        if (i == -1) {
            if (!rc9Var.n && rc9Var.r) {
                i8 = ((e) rc9Var).currentAccount;
                pq7.v1(i8).c4.edit().putInt("notify2_" + str, 0).apply();
            }
        } else if (i == 1) {
            i2 = ((e) rc9Var).currentAccount;
            SharedPreferences sharedPreferences = pq7.v1(i2).c4;
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putBoolean("custom_" + str, true);
            i3 = ((e) rc9Var).currentAccount;
            TLRPC.Dialog dialog = (TLRPC.Dialog) pq7.v1(i3).W.f(j2);
            if (rc9Var.r) {
                edit.putInt("notify2_" + str, 0);
                if (j == 0) {
                    i7 = ((e) rc9Var).currentAccount;
                    et7.a0(i7).J1(j2, 0L);
                    if (dialog != null) {
                        dialog.notify_settings = new TLRPC.TL_peerNotifySettings();
                    }
                }
            } else {
                edit.putInt("notify2_" + str, 2);
                if (j == 0) {
                    i4 = ((e) rc9Var).currentAccount;
                    h58.n(i4).N(j2);
                    i5 = ((e) rc9Var).currentAccount;
                    et7.a0(i5).J1(j2, 1L);
                    if (dialog != null) {
                        TLRPC.TL_peerNotifySettings tL_peerNotifySettings = new TLRPC.TL_peerNotifySettings();
                        dialog.notify_settings = tL_peerNotifySettings;
                        tL_peerNotifySettings.mute_until = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
            }
            edit.apply();
            i6 = ((e) rc9Var).currentAccount;
            h58.n(i6).c0(rc9Var.f, rc9Var.h, true);
            if (rc9Var.s != null) {
                v58 v58Var = new v58();
                v58Var.d = j2;
                v58Var.b = true;
                int f = yz6.f("notify2_", str, sharedPreferences, 0);
                v58Var.c = f;
                if (f != 0) {
                    v58Var.a = yz6.f("notifyuntil_", str, sharedPreferences, 0);
                }
                rc9Var.s.h(v58Var);
            }
        }
        rc9Var.finishFragment();
    }
}
