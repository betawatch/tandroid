package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements cv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // cv7
    public final void a(int i) {
        bm.f3(new cl7(this, a37.j(i, "app_badge_count"), (byte) 20));
    }

    @Override // cv7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
