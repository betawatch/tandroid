package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements wp7 {
    @Override // wp7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", zp7.d.getPackageName());
        intent.putExtra("badge_count_class_name", zp7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (zp7.a(intent)) {
            pm.h3(new pl(intent, (byte) 3));
        }
    }

    @Override // wp7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
