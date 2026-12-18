package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements i18 {
    @Override // i18
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", l18.d.getPackageName());
        intent.putExtra("badge_count_class_name", l18.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (l18.a(intent)) {
            cm.f3(new cl(intent, (byte) 3));
        }
    }

    @Override // i18
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
