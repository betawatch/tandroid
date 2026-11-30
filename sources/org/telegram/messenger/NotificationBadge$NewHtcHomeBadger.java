package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements zp7 {
    @Override // zp7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", bq7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", bq7.d.getPackageName());
        intent2.putExtra("count", i);
        if (bq7.a(intent) || bq7.a(intent2)) {
            hl.d3(new co7(intent, intent2, (byte) 8));
        }
    }

    @Override // zp7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
