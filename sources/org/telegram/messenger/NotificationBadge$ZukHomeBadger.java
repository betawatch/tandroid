package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements r28 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // r28
    public final void a(int i) {
        an.h3(new y18(this, de9.i(i, "app_badge_count"), (byte) 4));
    }

    @Override // r28
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
