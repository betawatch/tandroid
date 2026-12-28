package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements mv7 {
    @Override // mv7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", ov7.d.getPackageName());
        intent.putExtra("badge_count_class_name", ov7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (ov7.a(intent)) {
            nm.h3(new nl(intent, (byte) 3));
        }
    }

    @Override // mv7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
