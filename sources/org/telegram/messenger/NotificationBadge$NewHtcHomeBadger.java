package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements mt7 {
    @Override // mt7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", ot7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", ot7.d.getPackageName());
        intent2.putExtra("count", i);
        if (ot7.a(intent) || ot7.a(intent2)) {
            ul.e3(new sj7(intent, intent2, (byte) 17));
        }
    }

    @Override // mt7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
