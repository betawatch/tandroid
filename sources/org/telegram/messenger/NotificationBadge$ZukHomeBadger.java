package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements i18 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // i18
    public final void a(int i) {
        cm.f3(new j18(this, le9.j(i, "app_badge_count"), (byte) 1));
    }

    @Override // i18
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
