package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements gv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // gv7
    public final void a(int i) {
        bm.f3(new gl7(this, e37.j(i, "app_badge_count"), (byte) 21));
    }

    @Override // gv7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
