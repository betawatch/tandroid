package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements d28 {
    @Override // d28
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", g28.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", g28.d.getPackageName());
        intent2.putExtra("count", i);
        if (g28.a(intent) || g28.a(intent2)) {
            an.h3(new n18(intent, intent2, (byte) 2));
        }
    }

    @Override // d28
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
