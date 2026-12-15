package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements gv7 {
    @Override // gv7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", iv7.d.getPackageName());
        intent.putExtra("badge_count_class_name", iv7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (iv7.a(intent)) {
            bm.f3(new bl(intent, (byte) 3));
        }
    }

    @Override // gv7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
