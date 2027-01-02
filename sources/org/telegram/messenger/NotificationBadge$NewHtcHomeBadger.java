package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements wp7 {
    @Override // wp7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", zp7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", zp7.d.getPackageName());
        intent2.putExtra("count", i);
        if (zp7.a(intent) || zp7.a(intent2)) {
            pm.h3(new qo7(intent, intent2, (byte) 5));
        }
    }

    @Override // wp7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
