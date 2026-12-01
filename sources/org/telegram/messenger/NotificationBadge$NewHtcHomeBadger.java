package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements cr7 {
    @Override // cr7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", er7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", er7.d.getPackageName());
        intent2.putExtra("count", i);
        if (er7.a(intent) || er7.a(intent2)) {
            gl.d3(new cp7(intent, intent2, (byte) 8));
        }
    }

    @Override // cr7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
