package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements rr7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // rr7
    public final void a(int i) {
        ol.d3(new rp7(this, my6.j(i, "app_badge_count"), (byte) 9));
    }

    @Override // rr7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
