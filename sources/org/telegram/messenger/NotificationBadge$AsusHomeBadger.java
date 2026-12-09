package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements ru7 {
    @Override // ru7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", tu7.d.getPackageName());
        intent.putExtra("badge_count_class_name", tu7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (tu7.a(intent)) {
            bm.f3(new bl(intent, (byte) 3));
        }
    }

    @Override // ru7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
