package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            pl.e3(new pk(intent, (byte) 3));
        }
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
