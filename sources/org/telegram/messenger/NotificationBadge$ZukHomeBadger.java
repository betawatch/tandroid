package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements fv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // fv7
    public final void a(int i) {
        bm.f3(new fl7(this, d37.j(i, "app_badge_count"), (byte) 21));
    }

    @Override // fv7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
