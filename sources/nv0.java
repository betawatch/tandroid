// default package

import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class nv0 implements ax7, zh0, uz0 {
    public static void l(int i, long j) {
        wsb wsbVar;
        l2d c2 = mk7.w1(i).c2(j);
        if (c2 == null || (wsbVar = c2.bot_info) == null) {
            return;
        }
        String str = wsbVar.privacy_policy_url;
        if (str == null && str == null) {
            ArrayList<tsb> arrayList = wsbVar.commands;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = fj6.M0(2131753053, null);
                    break;
                }
                tsb tsbVar = arrayList.get(i2);
                i2++;
                if ("privacy".equals(tsbVar.command)) {
                    break;
                }
            }
        }
        if (str != null) {
            f21.u(a.b, str);
            return;
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        if (!(T instanceof yv1) || ((yv1) T).a() != j) {
            T.presentFragment(yv1.ra(j));
        }
        nm.i3(new bo0(i, j, (byte) 1), 150L);
    }
}
