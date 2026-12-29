package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements sw7 {
    @Override // sw7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", uw7.d.getPackageName());
        intent.putExtra("badge_count_class_name", uw7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (uw7.a(intent)) {
            nm.h3(new nl(intent, (byte) 3));
        }
    }

    @Override // sw7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
