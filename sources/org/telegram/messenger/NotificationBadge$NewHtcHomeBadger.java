package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements lw7 {
    @Override // lw7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", nw7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", nw7.d.getPackageName());
        intent2.putExtra("count", i);
        if (nw7.a(intent) || nw7.a(intent2)) {
            bm.g3(new im7(intent, intent2, (byte) 23));
        }
    }

    @Override // lw7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
