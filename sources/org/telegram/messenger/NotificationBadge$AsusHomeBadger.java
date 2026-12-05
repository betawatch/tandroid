package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements ft7 {
    @Override // ft7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", ht7.d.getPackageName());
        intent.putExtra("badge_count_class_name", ht7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (ht7.a(intent)) {
            pl.e3(new pk(intent, (byte) 3));
        }
    }

    @Override // ft7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
