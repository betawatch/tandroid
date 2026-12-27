package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements d28 {
    @Override // d28
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", g28.d.getPackageName());
        intent.putExtra("badge_count_class_name", g28.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (g28.a(intent)) {
            an.h3(new am(intent, (byte) 3));
        }
    }

    @Override // d28
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
