package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements r28 {
    @Override // r28
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", u28.d.getPackageName());
        intent.putExtra("CNAME", u28.d.getClassName());
        intent.putExtra("COUNT", i);
        if (u28.a(intent)) {
            an.h3(new am(intent, (byte) 1));
        }
    }

    @Override // r28
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
