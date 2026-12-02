package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", ur7.d.getPackageName());
        intent.putExtra("badge_count_class_name", ur7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (ur7.a(intent)) {
            ol.d3(new ok(intent, (byte) 3));
        }
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
