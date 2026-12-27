package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements d28 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // d28
    public final void a(int i) {
        an.h3(new n18(this, dd9.i(i, "app_badge_count"), (byte) 3));
    }

    @Override // d28
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
