package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$NewHtcHomeBadger implements ru7 {
    @Override // ru7
    public final void a(int i) {
        Intent intent = new Intent("com.htc.launcher.action.SET_NOTIFICATION");
        intent.putExtra("com.htc.launcher.extra.COMPONENT", tu7.d.flattenToShortString());
        intent.putExtra("com.htc.launcher.extra.COUNT", i);
        Intent intent2 = new Intent("com.htc.launcher.action.UPDATE_SHORTCUT");
        intent2.putExtra("packagename", tu7.d.getPackageName());
        intent2.putExtra("count", i);
        if (tu7.a(intent) || tu7.a(intent2)) {
            bm.f3(new sk7(intent, intent2, (byte) 20));
        }
    }

    @Override // ru7
    public final List b() {
        return Arrays.asList("com.htc.launcher");
    }
}
