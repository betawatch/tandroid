// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc6 implements sp3 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ TLRPC.User c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;

    public /* synthetic */ oc6(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override // sp3
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((ls7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = wp7.w1(i3).u1(user);
                xoa.B(i3).o0(wp7.w1(i3).n1(j), tL_inputMediaGame, 0L, 0L);
                Bundle m = rw2.m("scrollToTopOnResume", true);
                if (cm3.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (cm3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (wp7.w1(i3).C(m, yp3Var, null, null)) {
                    q28.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new qx1(m), true, false);
                    break;
                }
                break;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((ls7) arrayList.get(0)).a;
                Bundle m2 = rw2.m("scrollToTopOnResume", true);
                if (cm3.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (cm3.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", nee.p(user));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (wp7.w1(i3).C(m2, yp3Var, null, null)) {
                    q28.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new qx1(m2), true, false);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ oc6(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
