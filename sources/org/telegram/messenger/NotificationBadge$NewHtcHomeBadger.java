package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements rr7 {
    @Override // rr7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", tr7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", tr7.d.getPackageName());
        intent2.putExtra("count", i);
        if (tr7.a(intent) || tr7.a(intent2)) {
            ol.d3(new rp7(intent, intent2, (byte) 8));
        }
    }

    @Override // rr7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
