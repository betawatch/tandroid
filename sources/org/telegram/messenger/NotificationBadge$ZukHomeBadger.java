package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements cp7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // cp7
    public final void a(int i) {
        hm.c3(new vn7(this, ow6.j(i, "app_badge_count"), (byte) 5));
    }

    @Override // cp7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
