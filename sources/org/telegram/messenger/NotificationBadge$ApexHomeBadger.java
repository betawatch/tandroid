package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements cv7 {
    @Override // cv7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", ev7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", ev7.d.getClassName());
        if (ev7.a(intent)) {
            bm.f3(new bl(intent, (byte) 2));
        }
    }

    @Override // cv7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
