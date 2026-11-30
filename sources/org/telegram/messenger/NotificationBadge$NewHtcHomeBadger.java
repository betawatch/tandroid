package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements so7 {
    @Override // so7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", uo7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", uo7.d.getPackageName());
        intent2.putExtra("count", i);
        if (uo7.a(intent) || uo7.a(intent2)) {
            gl.d3(new an7(intent, intent2, (byte) 7));
        }
    }

    @Override // so7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
