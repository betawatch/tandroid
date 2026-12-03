package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements rr7 {
    @Override // rr7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", tr7.d.getPackageName());
        intent.putExtra("CNAME", tr7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (tr7.a(intent)) {
            ol.d3(new ok(intent, (byte) 1));
        }
    }

    @Override // rr7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
