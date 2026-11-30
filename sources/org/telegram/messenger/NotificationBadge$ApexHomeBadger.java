package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements zp7 {
    @Override // zp7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", bq7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", bq7.d.getClassName());
        if (bq7.a(intent)) {
            hl.d3(new hk(intent, (byte) 2));
        }
    }

    @Override // zp7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
