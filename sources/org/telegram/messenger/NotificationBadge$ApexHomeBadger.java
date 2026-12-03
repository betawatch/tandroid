package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements rr7 {
    @Override // rr7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", tr7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", tr7.d.getClassName());
        if (tr7.a(intent)) {
            ol.d3(new ok(intent, (byte) 2));
        }
    }

    @Override // rr7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
