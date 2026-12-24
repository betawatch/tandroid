package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements lw7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // lw7
    public final void a(int i) {
        bm.g3(new im7(this, j47.j(i, "app_badge_count"), (byte) 24));
    }

    @Override // lw7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
