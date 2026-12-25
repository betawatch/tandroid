package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements j28 {
    @Override // j28
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", l28.d.getPackageName());
        intent.putExtra("badge_count_class_name", l28.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (l28.a(intent)) {
            cn.g3(new cm(intent, (byte) 3));
        }
    }

    @Override // j28
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
