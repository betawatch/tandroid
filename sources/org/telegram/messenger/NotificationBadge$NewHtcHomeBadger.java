package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements fu7 {
    @Override // fu7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", hu7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", hu7.d.getPackageName());
        intent2.putExtra("count", i);
        if (hu7.a(intent) || hu7.a(intent2)) {
            am.f3(new fk7(intent, intent2, (byte) 20));
        }
    }

    @Override // fu7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
