package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements zp7 {
    @Override // zp7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", bq7.d.getPackageName());
        intent.putExtra("CNAME", bq7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (bq7.a(intent)) {
            hl.d3(new hk(intent, (byte) 1));
        }
    }

    @Override // zp7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
