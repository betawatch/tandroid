package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements so7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // so7
    public final void a(int i) {
        gl.d3(new an7(this, uv6.j(i, "app_badge_count"), (byte) 8));
    }

    @Override // so7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
