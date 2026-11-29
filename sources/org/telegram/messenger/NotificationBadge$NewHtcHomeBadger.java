package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements cp7 {
    @Override // cp7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", ep7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", ep7.d.getPackageName());
        intent2.putExtra("count", i);
        if (ep7.a(intent) || ep7.a(intent2)) {
            hm.c3(new vn7(intent, intent2, (byte) 4));
        }
    }

    @Override // cp7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
