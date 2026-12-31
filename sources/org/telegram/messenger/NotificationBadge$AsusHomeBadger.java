package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements ks7 {
    @Override // ks7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", ms7.d.getPackageName());
        intent.putExtra("badge_count_class_name", ms7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (ms7.a(intent)) {
            pm.h3(new pl(intent, (byte) 3));
        }
    }

    @Override // ks7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
