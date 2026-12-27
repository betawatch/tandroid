package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements r28 {
    @Override // r28
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", u28.d.getPackageName());
        intent.putExtra("badge_count_class_name", u28.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (u28.a(intent)) {
            an.h3(new am(intent, (byte) 3));
        }
    }

    @Override // r28
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
