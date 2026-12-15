package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements iv7 {
    @Override // iv7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", kv7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", kv7.d.getPackageName());
        intent2.putExtra("count", i);
        if (kv7.a(intent) || kv7.a(intent2)) {
            bm.f3(new il7(intent, intent2, (byte) 20));
        }
    }

    @Override // iv7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
