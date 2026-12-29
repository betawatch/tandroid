package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements sw7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // sw7
    public final void a(int i) {
        nm.h3(new lv7(this, y69.i(i, "app_badge_count"), (byte) 6));
    }

    @Override // sw7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
