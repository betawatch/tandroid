package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements lw7 {
    @Override // lw7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", nw7.d.getPackageName());
        intent.putExtra("badge_count_class_name", nw7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (nw7.a(intent)) {
            bm.g3(new bl(intent, (byte) 3));
        }
    }

    @Override // lw7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
