package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements fu7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // fu7
    public final void a(int i) {
        am.f3(new fk7(this, xz6.j(i, "app_badge_count"), (byte) 21));
    }

    @Override // fu7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
