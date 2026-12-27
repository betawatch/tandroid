package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements r28 {
    @Override // r28
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", u28.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", u28.d.getPackageName());
        intent2.putExtra("count", i);
        if (u28.a(intent) || u28.a(intent2)) {
            an.h3(new y18(intent, intent2, (byte) 3));
        }
    }

    @Override // r28
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
