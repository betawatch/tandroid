package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements fu7 {
    @Override // fu7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", hu7.d.getPackageName());
        intent.putExtra("CNAME", hu7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (hu7.a(intent)) {
            am.f3(new al(intent, (byte) 1));
        }
    }

    @Override // fu7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
