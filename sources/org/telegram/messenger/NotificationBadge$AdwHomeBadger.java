package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements d28 {
    @Override // d28
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", g28.d.getPackageName());
        intent.putExtra("CNAME", g28.d.getClassName());
        intent.putExtra("COUNT", i);
        if (g28.a(intent)) {
            an.h3(new am(intent, (byte) 1));
        }
    }

    @Override // d28
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
