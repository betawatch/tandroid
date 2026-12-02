package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
