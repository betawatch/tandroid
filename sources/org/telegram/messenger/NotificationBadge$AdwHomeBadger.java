package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements cv7 {
    @Override // cv7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", ev7.d.getPackageName());
        intent.putExtra("CNAME", ev7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (ev7.a(intent)) {
            bm.f3(new bl(intent, (byte) 1));
        }
    }

    @Override // cv7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
