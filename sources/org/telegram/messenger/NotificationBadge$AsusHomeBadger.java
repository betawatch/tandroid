package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements cr7 {
    @Override // cr7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", er7.d.getPackageName());
        intent.putExtra("badge_count_class_name", er7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (er7.a(intent)) {
            gl.d3(new gk(intent, (byte) 3));
        }
    }

    @Override // cr7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
