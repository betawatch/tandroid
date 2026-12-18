package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements i18 {
    @Override // i18
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", l18.d.getPackageName());
        intent.putExtra("CNAME", l18.d.getClassName());
        intent.putExtra("COUNT", i);
        if (l18.a(intent)) {
            cm.f3(new cl(intent, (byte) 1));
        }
    }

    @Override // i18
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
