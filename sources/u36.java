// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class u36 implements ll3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLRPC.User c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public /* synthetic */ u36(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override // ll3
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                long j = ((nj7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = yg7.s1(i3).q1(user);
                cda.B(i3).o0(yg7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle l = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j)) {
                    l.putInt("enc_id", (int) (j & 4294967295L));
                } else if (uh3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (yg7.s1(i3).C(l, rl3Var, null, null)) {
                    ds7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new bw1(l), true, false);
                    break;
                }
                break;
            default:
                String str3 = LaunchActivity.C1;
                long j2 = ((nj7) arrayList.get(0)).a;
                Bundle l2 = wt2.l("scrollToTopOnResume", true);
                if (uh3.B(j2)) {
                    l2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (uh3.D(j2)) {
                    l2.putLong("user_id", j2);
                } else {
                    l2.putLong("chat_id", -j2);
                }
                l2.putString("attach_bot", lhc.p(user));
                if (str != null) {
                    l2.putString("attach_bot_start_command", str);
                }
                if (yg7.s1(i3).C(l2, rl3Var, null, null)) {
                    ds7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new bw1(l2), true, false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ u36(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
