package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements cv7 {
    @Override // cv7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", ev7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", ev7.d.getPackageName());
        intent2.putExtra("count", i);
        if (ev7.a(intent) || ev7.a(intent2)) {
            bm.f3(new cl7(intent, intent2, (byte) 19));
        }
    }

    @Override // cv7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
