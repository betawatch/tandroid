package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements sr7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // sr7
    public final void a(int i) {
        ol.d3(new sp7(this, ny6.j(i, "app_badge_count"), (byte) 9));
    }

    @Override // sr7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
