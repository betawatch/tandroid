package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements iv7 {
    @Override // iv7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", kv7.d.getPackageName());
        intent.putExtra("badge_count_class_name", kv7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (kv7.a(intent)) {
            bm.f3(new bl(intent, (byte) 3));
        }
    }

    @Override // iv7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
