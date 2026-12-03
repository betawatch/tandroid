package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements sr7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // sr7
    public final void a(int i) {
        pl.e3(new sp7(this, x07.j(i, "app_badge_count"), (byte) 9));
    }

    @Override // sr7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
