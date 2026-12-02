package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
