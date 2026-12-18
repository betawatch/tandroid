package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements i18 {
    @Override // i18
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", l18.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", l18.d.getClassName());
        if (l18.a(intent)) {
            cm.f3(new cl(intent, (byte) 2));
        }
    }

    @Override // i18
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
