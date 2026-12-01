package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements br7 {
    @Override // br7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", dr7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", dr7.d.getPackageName());
        intent2.putExtra("count", i);
        if (dr7.a(intent) || dr7.a(intent2)) {
            gl.d3(new cp7(intent, intent2, (byte) 7));
        }
    }

    @Override // br7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
