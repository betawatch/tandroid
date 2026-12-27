// default package

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class nw0 implements m28, si0, u01 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull c2 = wp7.w1(i).c2(j);
        if (c2 == null || (botInfo = c2.bot_info) == null) {
            return;
        }
        String str = botInfo.privacy_policy_url;
        if (str == null && str == null) {
            ArrayList<TLRPC.BotCommand> arrayList = botInfo.commands;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = oo6.M0(2131753053, null);
                    break;
                }
                TLRPC.BotCommand botCommand = arrayList.get(i2);
                i2++;
                if ("privacy".equals(botCommand.command)) {
                    break;
                }
            }
        }
        if (str != null) {
            f31.u(a.b, str);
            return;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        if (!(T instanceof qx1) || ((qx1) T).a() != j) {
            T.presentFragment(qx1.ra(j));
        }
        an.i3(new xo0(i, j, (byte) 1), 150L);
    }
}
