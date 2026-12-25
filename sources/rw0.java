// default package

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class rw0 implements r28, vi0, z01 {
    public static void l(int i, long j) {
        TL_bots.BotInfo botInfo;
        TLRPC.UserFull c2 = cq7.w1(i).c2(j);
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
                    str = uo6.M0(2131753053, null);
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
            k31.u(a.b, str);
            return;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        if (!(T instanceof wx1) || ((wx1) T).a() != j) {
            T.presentFragment(wx1.oa(j));
        }
        cn.h3(new ap0(i, j, (byte) 1), 150L);
    }
}
