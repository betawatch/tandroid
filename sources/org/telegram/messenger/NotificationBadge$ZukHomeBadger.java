package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
