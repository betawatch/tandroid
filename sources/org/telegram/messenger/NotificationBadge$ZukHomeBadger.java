package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements mv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // mv7
    public final void a(int i) {
        nm.h3(new wu7(this, g59.i(i, "app_badge_count"), (byte) 3));
    }

    @Override // mv7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
