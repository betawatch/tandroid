package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements j28 {
    @Override // j28
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", l28.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", l28.d.getPackageName());
        intent2.putExtra("count", i);
        if (l28.a(intent) || l28.a(intent2)) {
            cn.g3(new t18(intent, intent2, (byte) 2));
        }
    }

    @Override // j28
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
