package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class NotificationBadge$AsusHomeBadger implements lw7 {
    @Override // lw7
    public final void a(int i) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", i);
        intent.putExtra("badge_count_package_name", nw7.d.getPackageName());
        intent.putExtra("badge_count_class_name", nw7.d.getClassName());
        intent.putExtra("badge_vip_count", 0);
        if (nw7.a(intent)) {
            bm.g3(new bl(intent, (byte) 3));
        }
    }

    @Override // lw7
    public final List b() {
        return Arrays.asList("com.asus.launcher");
    }
}
