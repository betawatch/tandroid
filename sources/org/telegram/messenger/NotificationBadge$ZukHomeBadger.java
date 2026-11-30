package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements zp7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // zp7
    public final void a(int i) {
        hl.d3(new co7(this, uv6.j(i, "app_badge_count"), (byte) 9));
    }

    @Override // zp7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
