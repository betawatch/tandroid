package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements ft7 {
    @Override // ft7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", ht7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", ht7.d.getClassName());
        if (ht7.a(intent)) {
            pl.e3(new pk(intent, (byte) 2));
        }
    }

    @Override // ft7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
