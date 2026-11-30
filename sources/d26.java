// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d26 implements ak3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLRPC.User c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public /* synthetic */ d26(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override // ak3
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                long j = ((th7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = ef7.s1(i3).q1(user);
                kba.B(i3).o0(ef7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle l = ls2.l("scrollToTopOnResume", true);
                if (ig3.B(j)) {
                    l.putInt("enc_id", (int) (j & 4294967295L));
                } else if (ig3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (ef7.s1(i3).C(l, gk3Var, null, null)) {
                    lq7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new cv1(l), true, false);
                    break;
                }
                break;
            default:
                String str3 = LaunchActivity.C1;
                long j2 = ((th7) arrayList.get(0)).a;
                Bundle l2 = ls2.l("scrollToTopOnResume", true);
                if (ig3.B(j2)) {
                    l2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (ig3.D(j2)) {
                    l2.putLong("user_id", j2);
                } else {
                    l2.putLong("chat_id", -j2);
                }
                l2.putString("attach_bot", jfc.p(user));
                if (str != null) {
                    l2.putString("attach_bot_start_command", str);
                }
                if (ef7.s1(i3).C(l2, gk3Var, null, null)) {
                    lq7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new cv1(l2), true, false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ d26(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
