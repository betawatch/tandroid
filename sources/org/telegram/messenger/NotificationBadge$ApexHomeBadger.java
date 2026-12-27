package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements r28 {
    @Override // r28
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", u28.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", u28.d.getClassName());
        if (u28.a(intent)) {
            an.h3(new am(intent, (byte) 2));
        }
    }

    @Override // r28
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
